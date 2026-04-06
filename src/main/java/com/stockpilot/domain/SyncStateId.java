package com.stockpilot.domain;

import java.io.Serializable;
import java.util.Objects;

public class SyncStateId implements Serializable {
    private String ticker;
    private String dataType;

    public SyncStateId() {
    }

    public SyncStateId(String ticker, String dataType) {
        this.ticker = ticker;
        this.dataType = dataType;
    }

    public String getTicker() {
        return ticker;
    }

    public void setTicker(String ticker) {
        this.ticker = ticker;
    }

    public String getDataType() {
        return dataType;
    }

    public void setDataType(String dataType) {
        this.dataType = dataType;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        SyncStateId that = (SyncStateId) o;
        return Objects.equals(ticker, that.ticker) && Objects.equals(dataType, that.dataType);
    }

    @Override
    public int hashCode() {
        return Objects.hash(ticker, dataType);
    }
}
