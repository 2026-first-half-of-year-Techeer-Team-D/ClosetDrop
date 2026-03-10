package com.closetdrop.opensale.dto;

import lombok.AllArgsConstructor;
import lombok.Getter;

@Getter
@AllArgsConstructor
public class QueueStatusResponse {
    private Long openSaleId;
    private long position;
    private boolean canPurchase;
}
