package com.fynxt.trading.repository;

import com.fynxt.trading.entity.PortfolioHolding;
import jakarta.persistence.LockModeType;
import org.springframework.data.jpa.repository.*;
import org.springframework.data.repository.query.Param;

import java.util.List;
import java.util.Optional;

public interface PortfolioHoldingRepository extends JpaRepository<PortfolioHolding, Long> {

    List<PortfolioHolding> findByTraderTraderCode(String traderCode);

    @Lock(LockModeType.PESSIMISTIC_WRITE)
    @Query("""
            select h from PortfolioHolding h
            where h.trader.id = :traderId
            and h.stock = :stock
            """)
    Optional<PortfolioHolding> findForUpdate(
            @Param("traderId") Long traderId,
            @Param("stock") String stock
    );
}