package com.closetdrop.notification.service;

import com.closetdrop.common.exception.BusinessException;
import com.closetdrop.common.exception.ErrorCode;
import com.closetdrop.member.domain.Member;
import com.closetdrop.member.repository.MemberRepository;
import com.closetdrop.notification.domain.Notification;
import com.closetdrop.notification.dto.NotificationResponse;
import com.closetdrop.notification.dto.NotificationSubscribeRequest;
import com.closetdrop.notification.repository.NotificationRepository;
import com.closetdrop.opensale.domain.OpenSale;
import com.closetdrop.opensale.repository.OpenSaleRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.List;

@Service
@RequiredArgsConstructor
@Transactional(readOnly = true)
public class NotificationService {

    private final NotificationRepository notificationRepository;
    private final MemberRepository memberRepository;
    private final OpenSaleRepository openSaleRepository;

    @Transactional
    public NotificationResponse subscribe(Long memberId, NotificationSubscribeRequest request) {
        Member member = memberRepository.findById(memberId)
                .orElseThrow(() -> new BusinessException(ErrorCode.MEMBER_NOT_FOUND));
        OpenSale openSale = openSaleRepository.findById(request.getOpenSaleId())
                .orElseThrow(() -> new BusinessException(ErrorCode.SALE_NOT_ACTIVE));

        Notification notification = Notification.builder()
                .member(member)
                .openSale(openSale)
                .notified(false)
                .build();

        return NotificationResponse.from(notificationRepository.save(notification));
    }

    public List<NotificationResponse> findByMemberId(Long memberId) {
        return notificationRepository.findByMemberId(memberId).stream()
                .map(NotificationResponse::from)
                .toList();
    }
}
