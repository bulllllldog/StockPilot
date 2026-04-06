CREATE TABLE kline_5min (
    ticker  VARCHAR(10)   NOT NULL,
    ts      TIMESTAMP     NOT NULL,
    open    NUMERIC(12,4),
    high    NUMERIC(12,4),
    low     NUMERIC(12,4),
    close   NUMERIC(12,4),
    volume  BIGINT,
    PRIMARY KEY (ticker, ts)
);

CREATE INDEX idx_kline_ticker_ts ON kline_5min (ticker, ts DESC);

CREATE TABLE sync_state (
    ticker     VARCHAR(10) NOT NULL,
    data_type  VARCHAR(30) NOT NULL,
    last_sync  TIMESTAMP,
    PRIMARY KEY (ticker, data_type)
);

CREATE TABLE watchlist (
    id       INTEGER PRIMARY KEY AUTOINCREMENT,
    ticker   VARCHAR(10) UNIQUE NOT NULL,
    note     TEXT,
    added_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP
);
