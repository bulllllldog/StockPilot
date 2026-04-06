package com.stockpilot.repository;

import com.stockpilot.domain.SyncState;
import com.stockpilot.domain.SyncStateId;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.jdbc.AutoConfigureTestDatabase;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;

import java.time.LocalDateTime;
import java.util.Optional;

import static org.assertj.core.api.Assertions.assertThat;

@DataJpaTest
@AutoConfigureTestDatabase(replace = AutoConfigureTestDatabase.Replace.NONE)
class SyncStateRepositoryTest {

    @Autowired
    private SyncStateRepository syncStateRepository;

    @Test
    void testSaveAndFind() {
        LocalDateTime now = LocalDateTime.now();
        SyncState syncState = new SyncState("AAPL", "KLINE", now);

        syncStateRepository.save(syncState);

        SyncStateId id = new SyncStateId("AAPL", "KLINE");
        Optional<SyncState> found = syncStateRepository.findById(id);

        assertThat(found).isPresent();
        assertThat(found.get().getLastSync()).isEqualTo(now);
    }

    @Test
    void testFindByTickerAndDataType() {
        LocalDateTime now = LocalDateTime.now();
        syncStateRepository.save(new SyncState("AAPL", "KLINE", now));
        syncStateRepository.save(new SyncState("AAPL", "FINANCIAL", now.minusDays(1)));
        syncStateRepository.save(new SyncState("TSLA", "KLINE", now.minusHours(2)));

        Optional<SyncState> found = syncStateRepository.findByTickerAndDataType("AAPL", "KLINE");

        assertThat(found).isPresent();
        assertThat(found.get().getLastSync()).isEqualTo(now);
    }

    @Test
    void testUpdate() {
        LocalDateTime initialTime = LocalDateTime.of(2024, 1, 1, 10, 0);
        SyncState syncState = new SyncState("AAPL", "KLINE", initialTime);
        syncStateRepository.save(syncState);

        LocalDateTime newTime = LocalDateTime.of(2024, 1, 2, 10, 0);
        syncState.setLastSync(newTime);
        syncStateRepository.save(syncState);

        Optional<SyncState> updated = syncStateRepository.findByTickerAndDataType("AAPL", "KLINE");

        assertThat(updated).isPresent();
        assertThat(updated.get().getLastSync()).isEqualTo(newTime);
    }

    @Test
    void testDelete() {
        SyncState syncState = new SyncState("AAPL", "KLINE", LocalDateTime.now());
        syncStateRepository.save(syncState);

        SyncStateId id = new SyncStateId("AAPL", "KLINE");
        syncStateRepository.deleteById(id);

        assertThat(syncStateRepository.findById(id)).isEmpty();
    }
}
