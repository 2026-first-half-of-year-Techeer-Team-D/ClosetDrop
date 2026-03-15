package com.closetdrop.payment.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Getter;

@Getter
public class PaymentConfirmRequest {

    @NotNull
    private Long orderId;

    @NotBlank
    private String paymentKey;

    private int amount;
}
