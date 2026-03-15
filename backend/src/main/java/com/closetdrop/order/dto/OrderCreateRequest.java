package com.closetdrop.order.dto;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;
import lombok.Getter;

@Getter
public class OrderCreateRequest {

    @NotNull
    private Long productId;

    @Min(1)
    private int quantity;
}
