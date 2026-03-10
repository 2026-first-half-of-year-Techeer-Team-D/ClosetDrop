package com.closetdrop.opensale.dto;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;
import lombok.Getter;
import java.time.LocalDateTime;

@Getter
public class OpenSaleCreateRequest {

    @NotNull
    private Long productId;

    @Min(1)
    private int totalStock;

    @NotNull
    private LocalDateTime openAt;

    private LocalDateTime closeAt;
}
