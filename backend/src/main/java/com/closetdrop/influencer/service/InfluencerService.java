package com.closetdrop.influencer.service;

import com.closetdrop.common.exception.BusinessException;
import com.closetdrop.common.exception.ErrorCode;
import com.closetdrop.influencer.domain.Influencer;
import com.closetdrop.influencer.dto.InfluencerRegisterRequest;
import com.closetdrop.influencer.dto.InfluencerResponse;
import com.closetdrop.influencer.repository.InfluencerRepository;
import com.closetdrop.member.domain.Member;
import com.closetdrop.member.repository.MemberRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
@Transactional(readOnly = true)
public class InfluencerService {

    private final InfluencerRepository influencerRepository;
    private final MemberRepository memberRepository;

    @Transactional
    public InfluencerResponse register(Long memberId, InfluencerRegisterRequest request) {
        Member member = memberRepository.findById(memberId)
                .orElseThrow(() -> new BusinessException(ErrorCode.MEMBER_NOT_FOUND));

        Influencer influencer = Influencer.builder()
                .member(member)
                .shopName(request.getShopName())
                .description(request.getDescription())
                .instagramHandle(request.getInstagramHandle())
                .followerCount(request.getFollowerCount())
                .build();

        return InfluencerResponse.from(influencerRepository.save(influencer));
    }

    public InfluencerResponse findByMemberId(Long memberId) {
        Influencer influencer = influencerRepository.findByMemberId(memberId)
                .orElseThrow(() -> new BusinessException(ErrorCode.MEMBER_NOT_FOUND));
        return InfluencerResponse.from(influencer);
    }
}
