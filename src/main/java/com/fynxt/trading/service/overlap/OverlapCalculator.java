package com.fynxt.trading.service.overlap;

import java.util.Set;

public class OverlapCalculator {

    public double calculateOverlap(
            Set<String> portfolio,
            Set<String> basket
    ) {

        long common =
                portfolio.stream()
                        .filter(basket::contains)
                        .count();

        return (2.0 * common /
                (portfolio.size() + basket.size())) * 100;
    }
}