package com.closetdrop.influencer.controller;

import com.closetdrop.common.response.ApiResponse;
import com.closetdrop.influencer.dto.InfluencerRegisterRequest;
import com.closetdrop.influencer.dto.InfluencerResponse;
import com.closetdrop.influencer.service.InfluencerService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/influencers")
@RequiredArgsConstructor
public class InfluencerController {

    private final InfluencerService influencerService;

    @PostMapping
    public ResponseEntity<ApiResponse<InfluencerResponse>> register(
            @RequestParam Long memberId,
            @Valid @RequestBody InfluencerRegisterRequest request) {
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(ApiResponse.ok(influencerService.register(memberId, request)));
    }

    @GetMapping("/me")
    public ResponseEntity<ApiResponse<InfluencerResponse>> getMyInfo(@RequestParam Long memberId) {
        return ResponseEntity.ok(ApiResponse.ok(influencerService.findByMemberId(memberId)));
    }
}
