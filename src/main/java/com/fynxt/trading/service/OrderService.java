package com.fynxt.trading.service;

import com.fynxt.trading.dto.request.PlaceOrderRequest;

public interface OrderService {

    Long placeOrder(PlaceOrderRequest request);

    void fillOrder(Long orderId);

    void cancelOrder(Long orderId);
}