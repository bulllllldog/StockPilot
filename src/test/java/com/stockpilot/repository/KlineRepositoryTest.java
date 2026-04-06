package com.stockpilot.repository;

import com.stockpilot.domain.Kline;
import com.stockpilot.domain.KlineId;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.jdbc.AutoConfigureTestDatabase;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

import static org.assertj.core.api.Assertions.assertThat;

@DataJpaTest
@AutoConfigureTestDatabase(replace = AutoConfigureTestDatabase.Replace.NONE)
class KlineRepositoryTest {

    @Autowired
    private KlineRepository klineRepository;

    @Test
    void testSaveAndFind() {
        Kline kline = new Kline(
                "AAPL",
                LocalDateTime.of(2024, 1, 1, 9, 30),
                new BigDecimal("150.00"),
                new BigDecimal("151.00"),
                new BigDecimal("149.50"),
                new BigDecimal("150.50"),
                1000000L
        );

        klineRepository.save(kline);

        KlineId id = new KlineId("AAPL", LocalDateTime.of(2024, 1, 1, 9, 30));
        Optional<Kline> found = klineRepository.findById(id);

        assertThat(found).isPresent();
        assertThat(found.get().getClose()).isEqualByComparingTo(new BigDecimal("150.50"));
    }

    @Test
    void testCountByTicker() {
        klineRepository.save(new Kline("AAPL", LocalDateTime.of(2024, 1, 1, 9, 30),
                new BigDecimal("150"), new BigDecimal("151"), new BigDecimal("149"), new BigDecimal("150.5"), 1000000L));
        klineRepository.save(new Kline("AAPL", LocalDateTime.of(2024, 1, 1, 9, 35),
                new BigDecimal("150.5"), new BigDecimal("152"), new BigDecimal("150"), new BigDecimal("151"), 1100000L));
        klineRepository.save(new Kline("TSLA", LocalDateTime.of(2024, 1, 1, 9, 30),
                new BigDecimal("200"), new BigDecimal("201"), new BigDecimal("199"), new BigDecimal("200.5"), 500000L));

        assertThat(klineRepository.countByTicker("AAPL")).isEqualTo(2);
        assertThat(klineRepository.countByTicker("TSLA")).isEqualTo(1);
    }

    @Test
    void testFindMaxTsByTicker() {
        LocalDateTime time1 = LocalDateTime.of(2024, 1, 1, 9, 30);
        LocalDateTime time2 = LocalDateTime.of(2024, 1, 1, 9, 35);
        LocalDateTime time3 = LocalDateTime.of(2024, 1, 1, 9, 40);

        klineRepository.save(new Kline("AAPL", time1,
                new BigDecimal("150"), new BigDecimal("151"), new BigDecimal("149"), new BigDecimal("150.5"), 1000000L));
        klineRepository.save(new Kline("AAPL", time3,
                new BigDecimal("151"), new BigDecimal("152"), new BigDecimal("150"), new BigDecimal("151.5"), 1100000L));
        klineRepository.save(new Kline("AAPL", time2,
                new BigDecimal("150.5"), new BigDecimal("151.5"), new BigDecimal("150"), new BigDecimal("151"), 1050000L));

        Optional<LocalDateTime> maxTs = klineRepository.findMaxTsByTicker("AAPL");

        assertThat(maxTs).isPresent();
        assertThat(maxTs.get()).isEqualTo(time3);
    }

    @Test
    void testFindByTickerAndTsAfterOrderByTsAsc() {
        LocalDateTime time1 = LocalDateTime.of(2024, 1, 1, 9, 30);
        LocalDateTime time2 = LocalDateTime.of(2024, 1, 1, 9, 35);
        LocalDateTime time3 = LocalDateTime.of(2024, 1, 1, 9, 40);

        klineRepository.save(new Kline("AAPL", time1,
                new BigDecimal("150"), new BigDecimal("151"), new BigDecimal("149"), new BigDecimal("150.5"), 1000000L));
        klineRepository.save(new Kline("AAPL", time2,
                new BigDecimal("150.5"), new BigDecimal("151.5"), new BigDecimal("150"), new BigDecimal("151"), 1050000L));
        klineRepository.save(new Kline("AAPL", time3,
                new BigDecimal("151"), new BigDecimal("152"), new BigDecimal("150"), new BigDecimal("151.5"), 1100000L));

        List<Kline> klines = klineRepository.findByTickerAndTsAfterOrderByTsAsc("AAPL", time1);

        assertThat(klines).hasSize(2);
        assertThat(klines.get(0).getTs()).isEqualTo(time2);
        assertThat(klines.get(1).getTs()).isEqualTo(time3);
    }

    @Test
    void testDelete() {
        Kline kline = new Kline("AAPL", LocalDateTime.of(2024, 1, 1, 9, 30),
                new BigDecimal("150"), new BigDecimal("151"), new BigDecimal("149"), new BigDecimal("150.5"), 1000000L);
        klineRepository.save(kline);

        KlineId id = new KlineId("AAPL", LocalDateTime.of(2024, 1, 1, 9, 30));
        klineRepository.deleteById(id);

        assertThat(klineRepository.findById(id)).isEmpty();
    }
}
