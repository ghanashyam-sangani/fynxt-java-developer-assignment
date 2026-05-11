package com.fynxt.trading.dto.request;

import com.fynxt.trading.enums.OrderSide;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public record PlaceOrderRequest(

        @NotBlank
        String traderId,

        @NotBlank
        String stock,

        @NotBlank
        String sector,

        @Min(1)
        Integer quantity,

        @NotNull
        OrderSide side
) {
}