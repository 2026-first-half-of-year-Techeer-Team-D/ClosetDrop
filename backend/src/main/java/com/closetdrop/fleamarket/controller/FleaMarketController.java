package com.closetdrop.fleamarket.controller;

import com.closetdrop.common.response.ApiResponse;
import com.closetdrop.fleamarket.dto.FleaMarketCreateRequest;
import com.closetdrop.fleamarket.dto.FleaMarketResponse;
import com.closetdrop.fleamarket.service.FleaMarketService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/flea-markets")
@RequiredArgsConstructor
public class FleaMarketController {

    private final FleaMarketService fleaMarketService;

    @PostMapping
    public ResponseEntity<ApiResponse<FleaMarketResponse>> create(
            @RequestParam Long influencerId,
            @Valid @RequestBody FleaMarketCreateRequest request) {
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(ApiResponse.ok(fleaMarketService.create(influencerId, request)));
    }

    @GetMapping
    public ResponseEntity<ApiResponse<List<FleaMarketResponse>>> getByInfluencer(
            @RequestParam Long influencerId) {
        return ResponseEntity.ok(ApiResponse.ok(fleaMarketService.findByInfluencerId(influencerId)));
    }
}
