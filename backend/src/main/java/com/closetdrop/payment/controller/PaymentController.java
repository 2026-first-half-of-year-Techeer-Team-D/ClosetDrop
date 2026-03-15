package com.closetdrop.payment.controller;

import com.closetdrop.common.response.ApiResponse;
import com.closetdrop.payment.dto.PaymentConfirmRequest;
import com.closetdrop.payment.dto.PaymentResponse;
import com.closetdrop.payment.service.PaymentService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/payments")
@RequiredArgsConstructor
public class PaymentController {

    private final PaymentService paymentService;

    @PostMapping("/confirm")
    public ResponseEntity<ApiResponse<PaymentResponse>> confirm(
            @Valid @RequestBody PaymentConfirmRequest request) {
        return ResponseEntity.ok(ApiResponse.ok(paymentService.confirm(request)));
    }
}
