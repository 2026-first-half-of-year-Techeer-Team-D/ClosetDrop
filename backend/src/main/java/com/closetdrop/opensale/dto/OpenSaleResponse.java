package com.closetdrop.opensale.dto;

import com.closetdrop.opensale.domain.OpenSale;
import com.closetdrop.opensale.domain.OpenSaleStatus;
import lombok.Builder;
import lombok.Getter;
import java.time.LocalDateTime;

@Getter
@Builder
public class OpenSaleResponse {
    private Long id;
    private Long productId;
    private String productName;
    private int totalStock;
    private OpenSaleStatus status;
    private LocalDateTime openAt;
    private LocalDateTime closeAt;

    public static OpenSaleResponse from(OpenSale sale) {
        return OpenSaleResponse.builder()
                .id(sale.getId())
                .productId(sale.getProduct().getId())
                .productName(sale.getProduct().getName())
                .totalStock(sale.getTotalStock())
                .status(sale.getStatus())
                .openAt(sale.getOpenAt())
                .closeAt(sale.getCloseAt())
                .build();
    }
}
