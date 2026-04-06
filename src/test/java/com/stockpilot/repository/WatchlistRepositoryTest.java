package com.stockpilot.repository;

import com.stockpilot.domain.Watchlist;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.jdbc.AutoConfigureTestDatabase;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;
import org.springframework.transaction.annotation.Transactional;

import java.util.Optional;

import static org.assertj.core.api.Assertions.assertThat;

@DataJpaTest
@AutoConfigureTestDatabase(replace = AutoConfigureTestDatabase.Replace.NONE)
class WatchlistRepositoryTest {

    @Autowired
    private WatchlistRepository watchlistRepository;

    @Test
    void testSaveAndFind() {
        Watchlist watchlist = new Watchlist(null, "AAPL", "Apple Inc.", null);

        Watchlist saved = watchlistRepository.save(watchlist);

        assertThat(saved.getId()).isNotNull();
        assertThat(saved.getAddedAt()).isNotNull();

        Optional<Watchlist> found = watchlistRepository.findById(saved.getId());
        assertThat(found).isPresent();
        assertThat(found.get().getTicker()).isEqualTo("AAPL");
    }

    @Test
    void testFindByTicker() {
        watchlistRepository.save(new Watchlist(null, "AAPL", "Apple Inc.", null));
        watchlistRepository.save(new Watchlist(null, "TSLA", "Tesla Inc.", null));

        Optional<Watchlist> found = watchlistRepository.findByTicker("AAPL");

        assertThat(found).isPresent();
        assertThat(found.get().getNote()).isEqualTo("Apple Inc.");
    }

    @Test
    void testExistsByTicker() {
        watchlistRepository.save(new Watchlist(null, "AAPL", "Apple Inc.", null));

        assertThat(watchlistRepository.existsByTicker("AAPL")).isTrue();
        assertThat(watchlistRepository.existsByTicker("TSLA")).isFalse();
    }

    @Test
    @Transactional
    void testDeleteByTicker() {
        watchlistRepository.save(new Watchlist(null, "AAPL", "Apple Inc.", null));
        watchlistRepository.save(new Watchlist(null, "TSLA", "Tesla Inc.", null));

        watchlistRepository.deleteByTicker("AAPL");
        watchlistRepository.flush();

        assertThat(watchlistRepository.existsByTicker("AAPL")).isFalse();
        assertThat(watchlistRepository.existsByTicker("TSLA")).isTrue();
    }

    @Test
    void testAddedAtAutoFilled() {
        Watchlist watchlist = new Watchlist(null, "AAPL", "Apple Inc.", null);

        Watchlist saved = watchlistRepository.save(watchlist);

        assertThat(saved.getAddedAt()).isNotNull();
    }

    @Test
    void testUniqueTickerConstraint() {
        watchlistRepository.save(new Watchlist(null, "AAPL", "First", null));

        try {
            watchlistRepository.save(new Watchlist(null, "AAPL", "Second", null));
            watchlistRepository.flush();
            assertThat(false).as("Should have thrown exception for duplicate ticker").isTrue();
        } catch (Exception e) {
            assertThat(e).isNotNull();
        }
    }
}
