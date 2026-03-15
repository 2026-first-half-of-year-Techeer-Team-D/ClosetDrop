package com.closetdrop.fleamarket.dto;

import jakarta.validation.constraints.NotBlank;
import lombok.Getter;
import java.time.LocalDateTime;

@Getter
public class FleaMarketCreateRequest {

    @NotBlank
    private String title;

    private String description;

    private LocalDateTime scheduledAt;
}
