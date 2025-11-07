CREATE TABLE IF NOT EXISTS balance (
  merchant_id UUID PRIMARY KEY,
  amount_minor BIGINT NOT NULL DEFAULT 0,
  updated_at   TIMESTAMPTZ NOT NULL DEFAULT NOW(),
  CONSTRAINT fk_balance_merchant
    FOREIGN KEY (merchant_id) REFERENCES merchant(id)
);