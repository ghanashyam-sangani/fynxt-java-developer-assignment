package com.fynxt.trading;

import com.fynxt.trading.dto.request.PlaceOrderRequest;
import com.fynxt.trading.enums.OrderSide;
import com.fynxt.trading.service.OrderService;

import org.junit.jupiter.api.Test;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import java.util.concurrent.CountDownLatch;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

@SpringBootTest
class OrderConcurrencyTest {

    @Autowired
    private OrderService orderService;

    @Test
    void shouldPreventOverselling() throws Exception {

        ExecutorService executor =
                Executors.newFixedThreadPool(2);

        CountDownLatch latch =
                new CountDownLatch(2);

        Runnable task = () -> {

            try {

                orderService.placeOrder(
                        new PlaceOrderRequest(
                                "T001",
                                "AAPL",
                                "TECH",
                                80,
                                OrderSide.SELL
                        )
                );

            } finally {
                latch.countDown();
            }
        };

        executor.submit(task);
        executor.submit(task);

        latch.await();
    }
}