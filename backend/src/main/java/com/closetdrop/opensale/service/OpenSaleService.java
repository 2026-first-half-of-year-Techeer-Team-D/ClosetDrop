package com.closetdrop.opensale.service;

import com.closetdrop.common.exception.BusinessException;
import com.closetdrop.common.exception.ErrorCode;
import com.closetdrop.opensale.domain.OpenSale;
import com.closetdrop.opensale.dto.OpenSaleCreateRequest;
import com.closetdrop.opensale.dto.OpenSaleResponse;
import com.closetdrop.opensale.dto.QueueStatusResponse;
import com.closetdrop.opensale.repository.OpenSaleRepository;
import com.closetdrop.product.domain.Product;
import com.closetdrop.product.repository.ProductRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.data.redis.core.StringRedisTemplate;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
@Transactional(readOnly = true)
public class OpenSaleService {

    private final OpenSaleRepository openSaleRepository;
    private final ProductRepository productRepository;
    private final StringRedisTemplate redisTemplate;

    @Transactional
    public OpenSaleResponse create(OpenSaleCreateRequest request) {
        Product product = productRepository.findById(request.getProductId())
                .orElseThrow(() -> new BusinessException(ErrorCode.PRODUCT_NOT_FOUND));

        OpenSale sale = OpenSale.builder()
                .product(product)
                .totalStock(request.getTotalStock())
                .openAt(request.getOpenAt())
                .closeAt(request.getCloseAt())
                .build();

        return OpenSaleResponse.from(openSaleRepository.save(sale));
    }

    public List<OpenSaleResponse> findActive() {
        return openSaleRepository.findByStatus(
                com.closetdrop.opensale.domain.OpenSaleStatus.ACTIVE
        ).stream().map(OpenSaleResponse::from).toList();
    }

    public QueueStatusResponse getQueueStatus(Long openSaleId, Long memberId) {
        // TODO: Sprint 2 — Redis Sorted Set 기반 대기열 상태 조회
        return new QueueStatusResponse(openSaleId, 0, false);
    }
}
