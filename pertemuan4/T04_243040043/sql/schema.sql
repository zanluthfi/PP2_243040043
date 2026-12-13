CREATE DATABASE pp2_t04_243040043 CHARACTER SET utf8mb4;
USE pp2_t04_243040043;

CREATE TABLE barang (
    kode  VARCHAR(10)  PRIMARY KEY,
    nama  VARCHAR(100) NOT NULL,
    stok  INT          NOT NULL,
    harga INT          NOT NULL,
    CHECK (stok >= 0),
    CHECK (harga >= 0)
);

INSERT INTO barang (kode, nama, stok, harga) VALUES
 ('B001', 'Buku Tulis', 20, 5000),
 ('B002', 'Pensil 2B', 15, 3000);
