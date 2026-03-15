package com.closetdrop.product.dto;

import com.closetdrop.product.domain.Product;
import com.closetdrop.product.domain.ProductStatus;
import lombok.Builder;
import lombok.Getter;

@Getter
@Builder
public class ProductResponse {
    private Long id;
    private Long fleaMarketId;
    private String name;
    private String description;
    private int price;
    private int stockQuantity;
    private String imageUrl;
    private ProductStatus status;

    public static ProductResponse from(Product product) {
        return ProductResponse.builder()
                .id(product.getId())
                .fleaMarketId(product.getFleaMarket().getId())
                .name(product.getName())
                .description(product.getDescription())
                .price(product.getPrice())
                .stockQuantity(product.getStockQuantity())
                .imageUrl(product.getImageUrl())
                .status(product.getStatus())
                .build();
    }
}
