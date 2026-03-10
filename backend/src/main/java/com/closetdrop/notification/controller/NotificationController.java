package com.closetdrop.notification.controller;

import com.closetdrop.common.response.ApiResponse;
import com.closetdrop.notification.dto.NotificationResponse;
import com.closetdrop.notification.dto.NotificationSubscribeRequest;
import com.closetdrop.notification.service.NotificationService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/notifications")
@RequiredArgsConstructor
public class NotificationController {

    private final NotificationService notificationService;

    @PostMapping("/subscribe")
    public ResponseEntity<ApiResponse<NotificationResponse>> subscribe(
            @RequestParam Long memberId,
            @Valid @RequestBody NotificationSubscribeRequest request) {
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(ApiResponse.ok(notificationService.subscribe(memberId, request)));
    }

    @GetMapping
    public ResponseEntity<ApiResponse<List<NotificationResponse>>> getMyNotifications(
            @RequestParam Long memberId) {
        return ResponseEntity.ok(ApiResponse.ok(notificationService.findByMemberId(memberId)));
    }
}
