package com.closetdrop.fleamarket.dto;

import com.closetdrop.fleamarket.domain.FleaMarket;
import com.closetdrop.fleamarket.domain.FleaMarketStatus;
import lombok.Builder;
import lombok.Getter;
import java.time.LocalDateTime;

@Getter
@Builder
public class FleaMarketResponse {
    private Long id;
    private Long influencerId;
    private String title;
    private String description;
    private FleaMarketStatus status;
    private LocalDateTime scheduledAt;
    private LocalDateTime createdAt;

    public static FleaMarketResponse from(FleaMarket market) {
        return FleaMarketResponse.builder()
                .id(market.getId())
                .influencerId(market.getInfluencer().getId())
                .title(market.getTitle())
                .description(market.getDescription())
                .status(market.getStatus())
                .scheduledAt(market.getScheduledAt())
                .createdAt(market.getCreatedAt())
                .build();
    }
}
