package com.closetdrop.notification.repository;

import com.closetdrop.notification.domain.Notification;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface NotificationRepository extends JpaRepository<Notification, Long> {
    List<Notification> findByMember_Id(Long memberId);
    List<Notification> findByOpenSale_IdAndNotifiedFalse(Long openSaleId);
    boolean existsByMember_IdAndOpenSale_Id(Long memberId, Long openSaleId);
}
