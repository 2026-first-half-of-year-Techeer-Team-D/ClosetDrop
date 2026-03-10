package com.closetdrop.opensale.controller;

import com.closetdrop.common.response.ApiResponse;
import com.closetdrop.opensale.dto.OpenSaleCreateRequest;
import com.closetdrop.opensale.dto.OpenSaleResponse;
import com.closetdrop.opensale.dto.QueueStatusResponse;
import com.closetdrop.opensale.service.OpenSaleService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/open-sales")
@RequiredArgsConstructor
public class OpenSaleController {

    private final OpenSaleService openSaleService;

    @PostMapping
    public ResponseEntity<ApiResponse<OpenSaleResponse>> create(
            @Valid @RequestBody OpenSaleCreateRequest request) {
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(ApiResponse.ok(openSaleService.create(request)));
    }

    @GetMapping("/active")
    public ResponseEntity<ApiResponse<List<OpenSaleResponse>>> getActive() {
        return ResponseEntity.ok(ApiResponse.ok(openSaleService.findActive()));
    }

    @GetMapping("/{openSaleId}/queue")
    public ResponseEntity<ApiResponse<QueueStatusResponse>> getQueueStatus(
            @PathVariable Long openSaleId,
            @RequestParam Long memberId) {
        return ResponseEntity.ok(ApiResponse.ok(openSaleService.getQueueStatus(openSaleId, memberId)));
    }
}
