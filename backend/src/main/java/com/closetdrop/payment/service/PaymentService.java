package com.closetdrop.payment.service;

import com.closetdrop.common.exception.BusinessException;
import com.closetdrop.common.exception.ErrorCode;
import com.closetdrop.order.domain.Order;
import com.closetdrop.order.repository.OrderRepository;
import com.closetdrop.payment.client.TossPaymentClient;
import com.closetdrop.payment.domain.Payment;
import com.closetdrop.payment.dto.PaymentConfirmRequest;
import com.closetdrop.payment.dto.PaymentResponse;
import com.closetdrop.payment.repository.PaymentRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
@Transactional(readOnly = true)
public class PaymentService {

    private final PaymentRepository paymentRepository;
    private final OrderRepository orderRepository;
    private final TossPaymentClient tossPaymentClient;

    @Transactional
    public PaymentResponse confirm(PaymentConfirmRequest request) {
        Order order = orderRepository.findById(request.getOrderId())
                .orElseThrow(() -> new BusinessException(ErrorCode.ORDER_NOT_FOUND));

        Payment payment = Payment.builder()
                .order(order)
                .amount(request.getAmount())
                .build();

        boolean success = tossPaymentClient.confirm(
                request.getPaymentKey(), order.getId(), request.getAmount());

        if (success) {
            payment.complete(request.getPaymentKey());
            order.confirm();
        } else {
            payment.fail();
            order.fail();
            // TODO: Sprint 2 — 보상 트랜잭션 (재고 복구)
        }

        return PaymentResponse.from(paymentRepository.save(payment));
    }
}
