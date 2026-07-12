package com.main.models.entity;

public class dataAlternatif {
    public int idAlternatif;
    public String product;
    public int price;       // K1 - Harga Produk
    public int quantity;    // K2 - Jumlah Produk Terjual
    public int pendapatan;  // K3 - Jumlah Pendapatan Per Produk
    public int frekuensi;   // K4 - Jumlah Frekuensi Produk Terjual Perhari
    public int stokTersedia;  // K5 - Stok Tersedia
    public int stokTerpakai;  // K6 - Jumlah Stok Terpakai
    public double tingkatPemenuhan; // K7 - Tingkat Pemenuhan Stok
    public double rasioStok;        // K8 - Rasio Stok
    public String periode;

    public dataAlternatif(int idAlternatif, String product,
            int price, int quantity, int pendapatan, int frekuensi,
            int stokTersedia, int stokTerpakai, double tingkatPemenuhan, double rasioStok,
            String periode) {
        this.idAlternatif = idAlternatif;
        this.product = product;
        this.price = price;
        this.quantity = quantity;
        this.pendapatan = pendapatan;
        this.frekuensi = frekuensi;
        this.stokTersedia = stokTersedia;
        this.stokTerpakai = stokTerpakai;
        this.tingkatPemenuhan = tingkatPemenuhan;
        this.rasioStok = rasioStok;
        this.periode = periode;
    }

    public int getIdAlternatif() {
        return idAlternatif;
    }

    public String getProduct() {
        return product;
    }

    public int getPrice() {
        return price;
    }

    public int getQuantity() {
        return quantity;
    }

    public int getPendapatan() {
        return pendapatan;
    }

    public int getFrekuensi() {
        return frekuensi;
    }

    public int getStokTersedia() {
        return stokTersedia;
    }

    public int getStokTerpakai() {
        return stokTerpakai;
    }

    public double getTingkatPemenuhan() {
        return tingkatPemenuhan;
    }

    public double getRasioStok() {
        return rasioStok;
    }

    public String getPeriode() {
        return periode;
    }

}
