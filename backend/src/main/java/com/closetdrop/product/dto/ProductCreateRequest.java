package com.closetdrop.product.dto;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Getter;

@Getter
public class ProductCreateRequest {

    @NotNull
    private Long fleaMarketId;

    @NotBlank
    private String name;

    private String description;

    @Min(0)
    private int price;

    @Min(1)
    private int stockQuantity;

    private String imageUrl;
}
