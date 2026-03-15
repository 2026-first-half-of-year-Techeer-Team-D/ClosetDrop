package com.closetdrop.payment.client;

import org.springframework.stereotype.Component;

@Component
public class TossPaymentClient {

    // TODO: Sprint 2 — 토스페이먼츠 API 연동 (테스트 모드)
    public boolean confirm(String paymentKey, Long orderId, int amount) {
        return true;
    }

    public boolean cancel(String paymentKey, String reason) {
        return true;
    }
}
