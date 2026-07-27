package com.main.models.entity;

public class dataRangking {
    private int idRangking, idAlternatif, rank;
    private String product, periode;
    private double score;
    private String calculation;
    private double[] normalisasi;
    private double[] bobot;

    public dataRangking(int idRangking, int idAlternatif, String product, double score, int rank, String periode, String calculation, double[] normalisasi, double[] bobot) {
        this.idRangking = idRangking;
        this.idAlternatif = idAlternatif;
        this.product = product;
        this.score = score;
        this.rank = rank;
        this.periode = periode;
        this.calculation = calculation;
        this.normalisasi = normalisasi;
        this.bobot = bobot;
    }

    public int getIdRangking() {
        return idRangking;
    }

    public int getIdAlternatif() {
        return idAlternatif;
    }

    public String getProduct() {
        return product;
    }

    public double getScore() {
        return score;
    }

    public int getRank() {
        return rank;
    }

    public String getPeriode() {
        return periode;
    }

    public String getCalculation() {
        return calculation;
    }

    public double[] getNormalisasi() {
        return normalisasi;
    }

    public double[] getBobot() {
        return bobot;
    }
}
