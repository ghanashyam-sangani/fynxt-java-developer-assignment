package com.fynxt.trading.repository;

import com.fynxt.trading.entity.Trader;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface TraderRepository extends JpaRepository<Trader, Long> {

    Optional<Trader> findByTraderCode(String traderCode);
}