package com.closetdrop.notification.dto;

import jakarta.validation.constraints.NotNull;
import lombok.Getter;

@Getter
public class NotificationSubscribeRequest {

    @NotNull
    private Long openSaleId;
}
