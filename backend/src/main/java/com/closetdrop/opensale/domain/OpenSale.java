package com.closetdrop.opensale.domain;

import com.closetdrop.product.domain.Product;
import jakarta.persistence.*;
import lombok.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "open_sales")
@Getter
@NoArgsConstructor(access = AccessLevel.PROTECTED)
@AllArgsConstructor
@Builder
public class OpenSale {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "product_id", nullable = false)
    private Product product;

    @Column(nullable = false)
    private int totalStock;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private OpenSaleStatus status;

    @Column(nullable = false)
    private LocalDateTime openAt;

    private LocalDateTime closeAt;

    @Column(nullable = false, updatable = false)
    private LocalDateTime createdAt;

    @PrePersist
    protected void onCreate() {
        this.createdAt = LocalDateTime.now();
        if (this.status == null) {
            this.status = OpenSaleStatus.SCHEDULED;
        }
    }

    public void activate() {
        this.status = OpenSaleStatus.ACTIVE;
    }

    public void end() {
        this.status = OpenSaleStatus.ENDED;
    }

    public void soldOut() {
        this.status = OpenSaleStatus.SOLD_OUT;
    }
}
