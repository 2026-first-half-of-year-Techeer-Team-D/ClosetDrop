package com.closetdrop.fleamarket.repository;

import com.closetdrop.fleamarket.domain.FleaMarket;
import com.closetdrop.fleamarket.domain.FleaMarketStatus;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface FleaMarketRepository extends JpaRepository<FleaMarket, Long> {
    List<FleaMarket> findByInfluencerId(Long influencerId);
    List<FleaMarket> findByStatus(FleaMarketStatus status);
}
