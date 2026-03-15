package com.closetdrop.order.repository;

import com.closetdrop.order.domain.Order;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface OrderRepository extends JpaRepository<Order, Long> {
    List<Order> findByMember_Id(Long memberId);
    List<Order> findByProduct_Id(Long productId);
}
