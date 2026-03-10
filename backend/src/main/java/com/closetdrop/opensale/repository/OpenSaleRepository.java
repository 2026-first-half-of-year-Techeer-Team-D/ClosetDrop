package com.closetdrop.opensale.repository;

import com.closetdrop.opensale.domain.OpenSale;
import com.closetdrop.opensale.domain.OpenSaleStatus;
import org.springframework.data.jpa.repository.JpaRepository;
import java.time.LocalDateTime;
import java.util.List;

public interface OpenSaleRepository extends JpaRepository<OpenSale, Long> {
    List<OpenSale> findByStatus(OpenSaleStatus status);
    List<OpenSale> findByStatusAndOpenAtBefore(OpenSaleStatus status, LocalDateTime time);
}
