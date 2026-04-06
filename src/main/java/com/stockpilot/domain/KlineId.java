package com.stockpilot.domain;

import java.io.Serializable;
import java.time.LocalDateTime;
import java.util.Objects;

public class KlineId implements Serializable {
    private String ticker;
    private LocalDateTime ts;

    public KlineId() {
    }

    public KlineId(String ticker, LocalDateTime ts) {
        this.ticker = ticker;
        this.ts = ts;
    }

    public String getTicker() {
        return ticker;
    }

    public void setTicker(String ticker) {
        this.ticker = ticker;
    }

    public LocalDateTime getTs() {
        return ts;
    }

    public void setTs(LocalDateTime ts) {
        this.ts = ts;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        KlineId klineId = (KlineId) o;
        return Objects.equals(ticker, klineId.ticker) && Objects.equals(ts, klineId.ts);
    }

    @Override
    public int hashCode() {
        return Objects.hash(ticker, ts);
    }
}
