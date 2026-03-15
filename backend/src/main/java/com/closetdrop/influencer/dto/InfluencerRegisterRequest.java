package com.closetdrop.influencer.dto;

import jakarta.validation.constraints.NotBlank;
import lombok.Getter;

@Getter
public class InfluencerRegisterRequest {

    @NotBlank
    private String shopName;

    private String description;

    private String instagramHandle;

    private int followerCount;
}
