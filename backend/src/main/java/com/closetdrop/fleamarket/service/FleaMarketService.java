package com.closetdrop.fleamarket.service;

import com.closetdrop.common.exception.BusinessException;
import com.closetdrop.common.exception.ErrorCode;
import com.closetdrop.fleamarket.domain.FleaMarket;
import com.closetdrop.fleamarket.dto.FleaMarketCreateRequest;
import com.closetdrop.fleamarket.dto.FleaMarketResponse;
import com.closetdrop.fleamarket.repository.FleaMarketRepository;
import com.closetdrop.influencer.domain.Influencer;
import com.closetdrop.influencer.repository.InfluencerRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.List;

@Service
@RequiredArgsConstructor
@Transactional(readOnly = true)
public class FleaMarketService {

    private final FleaMarketRepository fleaMarketRepository;
    private final InfluencerRepository influencerRepository;

    @Transactional
    public FleaMarketResponse create(Long influencerId, FleaMarketCreateRequest request) {
        Influencer influencer = influencerRepository.findById(influencerId)
                .orElseThrow(() -> new BusinessException(ErrorCode.MEMBER_NOT_FOUND));

        FleaMarket market = FleaMarket.builder()
                .influencer(influencer)
                .title(request.getTitle())
                .description(request.getDescription())
                .scheduledAt(request.getScheduledAt())
                .build();

        return FleaMarketResponse.from(fleaMarketRepository.save(market));
    }

    public List<FleaMarketResponse> findByInfluencerId(Long influencerId) {
        return fleaMarketRepository.findByInfluencerId(influencerId).stream()
                .map(FleaMarketResponse::from)
                .toList();
    }
}
