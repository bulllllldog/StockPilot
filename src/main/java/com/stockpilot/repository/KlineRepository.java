package com.stockpilot.repository;

import com.stockpilot.domain.Kline;
import com.stockpilot.domain.KlineId;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

@Repository
public interface KlineRepository extends JpaRepository<Kline, KlineId> {

    long countByTicker(String ticker);

    @Query("SELECT MAX(k.ts) FROM Kline k WHERE k.ticker = :ticker")
    Optional<LocalDateTime> findMaxTsByTicker(@Param("ticker") String ticker);

    List<Kline> findByTickerAndTsAfterOrderByTsAsc(String ticker, LocalDateTime after);
}
