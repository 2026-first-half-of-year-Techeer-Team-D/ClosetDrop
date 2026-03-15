package com.closetdrop.notification.dto;

import com.closetdrop.notification.domain.Notification;
import lombok.Builder;
import lombok.Getter;

@Getter
@Builder
public class NotificationResponse {
    private Long id;
    private Long memberId;
    private Long openSaleId;
    private boolean notified;

    public static NotificationResponse from(Notification notification) {
        return NotificationResponse.builder()
                .id(notification.getId())
                .memberId(notification.getMember().getId())
                .openSaleId(notification.getOpenSale().getId())
                .notified(notification.isNotified())
                .build();
    }
}
