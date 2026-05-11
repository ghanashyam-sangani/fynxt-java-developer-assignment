package com.fynxt.trading.service.impl;

import com.fynxt.trading.dto.request.PlaceOrderRequest;
import com.fynxt.trading.entity.Order;
import com.fynxt.trading.entity.PortfolioHolding;
import com.fynxt.trading.entity.Trader;
import com.fynxt.trading.enums.OrderSide;
import com.fynxt.trading.enums.OrderStatus;
import com.fynxt.trading.exception.BusinessException;
import com.fynxt.trading.repository.OrderRepository;
import com.fynxt.trading.repository.PortfolioHoldingRepository;
import com.fynxt.trading.repository.TraderRepository;
import com.fynxt.trading.service.OrderService;
import org.springframework.transaction.annotation.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class OrderServiceImpl implements OrderService {

    private final OrderRepository orderRepository;
    private final TraderRepository traderRepository;
    private final PortfolioHoldingRepository holdingRepository;

    @Override
    @Transactional
    public Long placeOrder(PlaceOrderRequest request) {

        Trader trader = traderRepository
                .findByTraderCode(request.traderId())
                .orElseThrow(() -> new BusinessException("Trader not found"));

        long pendingOrders =
                orderRepository.countByTraderIdAndStatus(
                        trader.getId(),
                        OrderStatus.PENDING
                );

        if (pendingOrders >= 3) {
            throw new BusinessException(
                    "Trader cannot have more than 3 pending orders"
            );
        }

        if (request.side() == OrderSide.SELL) {

            PortfolioHolding holding =
                    holdingRepository.findForUpdate(
                                    trader.getId(),
                                    request.stock())
                            .orElseThrow(() ->
                                    new BusinessException("No holdings found"));

            if (holding.getQuantity() < request.quantity()) {
                throw new BusinessException(
                        "Insufficient shares to sell");
            }
        }

        Order order = Order.builder()
                .trader(trader)
                .stock(request.stock())
                .sector(request.sector())
                .quantity(request.quantity())
                .side(request.side())
                .status(OrderStatus.PENDING)
                .build();

        return orderRepository.save(order).getId();
    }

    @Override
    @Transactional
    public void fillOrder(Long orderId) {

        Order order =
                orderRepository.findByIdForUpdate(orderId)
                        .orElseThrow(() ->
                                new BusinessException("Order not found"));

        if (order.getStatus() != OrderStatus.PENDING) {
            throw new BusinessException(
                    "Only pending orders can be filled");
        }

        PortfolioHolding holding =
                holdingRepository.findForUpdate(
                                order.getTrader().getId(),
                                order.getStock())
                        .orElse(
                                PortfolioHolding.builder()
                                        .trader(order.getTrader())
                                        .stock(order.getStock())
                                        .sector(order.getSector())
                                        .quantity(0)
                                        .build()
                        );

        if (order.getSide() == OrderSide.BUY) {
            holding.setQuantity(
                    holding.getQuantity() + order.getQuantity());
        } else {

            if (holding.getQuantity() < order.getQuantity()) {
                throw new BusinessException(
                        "Insufficient shares");
            }

            holding.setQuantity(
                    holding.getQuantity() - order.getQuantity());
        }

        holdingRepository.save(holding);

        order.setStatus(OrderStatus.FILLED);
    }

    @Override
    @Transactional
    public void cancelOrder(Long orderId) {

        Order order =
                orderRepository.findByIdForUpdate(orderId)
                        .orElseThrow(() ->
                                new BusinessException("Order not found"));

        if (order.getStatus() != OrderStatus.PENDING) {
            throw new BusinessException(
                    "Only pending orders can be cancelled");
        }

        order.setStatus(OrderStatus.CANCELLED);
    }
}