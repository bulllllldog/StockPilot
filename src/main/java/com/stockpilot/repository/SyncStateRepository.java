package com.stockpilot.repository;

import com.stockpilot.domain.SyncState;
import com.stockpilot.domain.SyncStateId;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface SyncStateRepository extends JpaRepository<SyncState, SyncStateId> {

    Optional<SyncState> findByTickerAndDataType(String ticker, String dataType);
}
