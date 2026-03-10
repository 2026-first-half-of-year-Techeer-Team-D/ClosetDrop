package com.closetdrop.product.service;

import com.closetdrop.common.exception.BusinessException;
import com.closetdrop.common.exception.ErrorCode;
import com.closetdrop.fleamarket.domain.FleaMarket;
import com.closetdrop.fleamarket.repository.FleaMarketRepository;
import com.closetdrop.product.domain.Product;
import com.closetdrop.product.dto.ProductCreateRequest;
import com.closetdrop.product.dto.ProductResponse;
import com.closetdrop.product.repository.ProductRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.List;

@Service
@RequiredArgsConstructor
@Transactional(readOnly = true)
public class ProductService {

    private final ProductRepository productRepository;
    private final FleaMarketRepository fleaMarketRepository;

    @Transactional
    public ProductResponse create(ProductCreateRequest request) {
        FleaMarket market = fleaMarketRepository.findById(request.getFleaMarketId())
                .orElseThrow(() -> new BusinessException(ErrorCode.PRODUCT_NOT_FOUND));

        Product product = Product.builder()
                .fleaMarket(market)
                .name(request.getName())
                .description(request.getDescription())
                .price(request.getPrice())
                .stockQuantity(request.getStockQuantity())
                .imageUrl(request.getImageUrl())
                .build();

        return ProductResponse.from(productRepository.save(product));
    }

    public List<ProductResponse> findByFleaMarketId(Long fleaMarketId) {
        return productRepository.findByFleaMarketId(fleaMarketId).stream()
                .map(ProductResponse::from)
                .toList();
    }

    public ProductResponse findById(Long id) {
        Product product = productRepository.findById(id)
                .orElseThrow(() -> new BusinessException(ErrorCode.PRODUCT_NOT_FOUND));
        return ProductResponse.from(product);
    }
}
