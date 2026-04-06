package com.stockpilot.domain;

import jakarta.persistence.*;

import java.time.LocalDateTime;

@Entity
@Table(name = "sync_state")
@IdClass(SyncStateId.class)
public class SyncState {

    @Id
    @Column(length = 10, nullable = false)
    private String ticker;

    @Id
    @Column(name = "data_type", length = 30, nullable = false)
    private String dataType;

    @Column(name = "last_sync")
    private LocalDateTime lastSync;

    public SyncState() {
    }

    public SyncState(String ticker, String dataType, LocalDateTime lastSync) {
        this.ticker = ticker;
        this.dataType = dataType;
        this.lastSync = lastSync;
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

    public LocalDateTime getLastSync() {
        return lastSync;
    }

    public void setLastSync(LocalDateTime lastSync) {
        this.lastSync = lastSync;
    }
}
