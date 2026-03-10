package com.closetdrop.payment.dto;

import com.closetdrop.payment.domain.Payment;
import com.closetdrop.payment.domain.PaymentStatus;
import lombok.Builder;
import lombok.Getter;
import java.time.LocalDateTime;

@Getter
@Builder
public class PaymentResponse {
    private Long id;
    private Long orderId;
    private int amount;
    private PaymentStatus status;
    private String paymentKey;
    private LocalDateTime paidAt;

    public static PaymentResponse from(Payment payment) {
        return PaymentResponse.builder()
                .id(payment.getId())
                .orderId(payment.getOrder().getId())
                .amount(payment.getAmount())
                .status(payment.getStatus())
                .paymentKey(payment.getPaymentKey())
                .paidAt(payment.getPaidAt())
                .build();
    }
}
