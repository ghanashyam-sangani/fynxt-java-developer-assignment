package com.fynxt.trading.dto.request;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;

public record AddHoldingRequest(

        @NotBlank
        String stock,

        @NotBlank
        String sector,

        @Min(1)
        Integer quantity
) {
}