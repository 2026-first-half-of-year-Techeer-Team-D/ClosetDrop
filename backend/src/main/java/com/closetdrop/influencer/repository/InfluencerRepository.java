package com.closetdrop.influencer.repository;

import com.closetdrop.influencer.domain.Influencer;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.Optional;

public interface InfluencerRepository extends JpaRepository<Influencer, Long> {
    Optional<Influencer> findByMemberId(Long memberId);
    boolean existsByMemberId(Long memberId);
}
