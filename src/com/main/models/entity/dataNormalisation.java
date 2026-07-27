package com.main.models.entity;

public class dataNormalisation {
    private int idNormalisation, idAlternatif;
    private String produk;
    private double k1, k2, k3, k4, k5, k6, k7, k8;
    private double[] val;
    private double[] max;
    private double[] min;
    private String[] tipe;

    public dataNormalisation(
        int idNormalisation,
        int idAlternatif,
        String produk,
        double[] val,
        double[] max,
        double[] min,
        String[] tipe,
        double k1, double k2, double k3, double k4,
        double k5, double k6, double k7, double k8
    ) {
        this.idNormalisation = idNormalisation;
        this.idAlternatif = idAlternatif;
        this.produk = produk;

        this.val = val;
        this.max = max;
        this.min = min;
        this.tipe = tipe;

        this.k1 = k1;
        this.k2 = k2;
        this.k3 = k3;
        this.k4 = k4;
        this.k5 = k5;
        this.k6 = k6;
        this.k7 = k7;
        this.k8 = k8;
    }

    public int getIdNormalisation() {
        return idNormalisation;
    }

    public int getIdAlternatif() {
        return idAlternatif;
    }

    public String getProduct() {
        return produk;
    }

    public double getK1() {
        return k1;
    }

    public double getK2() {
        return k2;
    }

    public double getK3() {
        return k3;
    }

    public double getK4() {
        return k4;
    }

    public double getK5() {
        return k5;
    }

    public double getK6() {
        return k6;
    }

    public double getK7() {
        return k7;
    }

    public double getK8() {
        return k8;
    }

    public double[] getVal() {
        return val;
    }

    public double[] getMax() {
        return max;
    }

    public double[] getMin() {
        return min;
    }

    public String[] getTipe() {
        return tipe;
    }
    
}
