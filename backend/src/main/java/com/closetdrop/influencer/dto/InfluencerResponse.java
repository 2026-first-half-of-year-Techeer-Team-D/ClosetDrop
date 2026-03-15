package com.closetdrop.influencer.dto;

import com.closetdrop.influencer.domain.Influencer;
import lombok.Builder;
import lombok.Getter;

@Getter
@Builder
public class InfluencerResponse {
    private Long id;
    private Long memberId;
    private String shopName;
    private String description;
    private String instagramHandle;
    private int followerCount;

    public static InfluencerResponse from(Influencer influencer) {
        return InfluencerResponse.builder()
                .id(influencer.getId())
                .memberId(influencer.getMember().getId())
                .shopName(influencer.getShopName())
                .description(influencer.getDescription())
                .instagramHandle(influencer.getInstagramHandle())
                .followerCount(influencer.getFollowerCount())
                .build();
    }
}
