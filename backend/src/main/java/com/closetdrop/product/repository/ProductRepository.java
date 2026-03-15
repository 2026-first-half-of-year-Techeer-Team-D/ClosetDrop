package com.closetdrop.product.repository;

import com.closetdrop.product.domain.Product;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface ProductRepository extends JpaRepository<Product, Long> {
    List<Product> findByFleaMarketId(Long fleaMarketId);
}
