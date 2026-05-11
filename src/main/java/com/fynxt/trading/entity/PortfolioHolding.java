package com.fynxt.trading.entity;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(
        name = "portfolio_holdings",
        uniqueConstraints = {
                @UniqueConstraint(columnNames = {"trader_id", "stock"})
        }
)
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class PortfolioHolding {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    private Trader trader;

    private String stock;

    private String sector;

    private Integer quantity;

    @Version
    private Long version;
}