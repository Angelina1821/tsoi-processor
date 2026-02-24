CREATE TABLE IF NOT EXISTS сырые_события_парковки (
    идентификатор SERIAL PRIMARY KEY,
    госномер VARCHAR(20) NOT NULL,
    номер_парковки VARCHAR(50) NOT NULL,
    стоимость DECIMAL(10, 2) NOT NULL,
    способ_оплаты VARCHAR(50) NOT NULL,
    дата_события TIMESTAMP NOT NULL
);

CREATE INDEX idx_дата_события ON сырые_события_парковки(дата_события);