package com.main.views.popUp.popUpCalculation;

import java.util.List;

import com.main.components.*;
import com.main.components.panelApps.popUpPanel;
import com.main.models.entity.dataBobotKriteria;
import com.main.models.entity.dataNormalisation;
import com.main.models.entity.dataRangking;
import com.main.models.kriteria.loadDataKriteria;
import com.main.models.normalisation.loadDataNormalisation;
import com.main.models.rangking.loadDataRangking;
import com.main.routes.mainFrame;
import com.main.routes.dashboardAdminView;

public class popUpRangking extends popUpPanel {

    private mainFrame parentApp;
    private dashboardAdminView parentView;

    private int idRangking, idNormalisation;

    private panelRounded headerLine, normalisationLine, tipeKriteriaLine, calculationLine, fouterLine;

    private textLabel headerLabel, normalisationLabel, bobotKriteriaLabel, tipeKriteriaLabel;

    private textLabel idAlternatifLabel, produkLabel, scoreLabel, rankLabel, periodeLabel, calculationLabel;

    private textLabel k1Label, k2Label, k3Label, k4Label, k5Label, k6Label, k7Label, k8Label;

    private textLabel valueK1, valueK2, valueK3, valueK4, valueK5, valueK6, valueK7, valueK8;

    private textLabel tipeKriteriaK1, tipeKriteriaK2, tipeKriteriaK3, tipeKriteriaK4, tipeKriteriaK5, tipeKriteriaK6, tipeKriteriaK7, tipeKriteriaK8;

    private textLabel KriteriaK1, KriteriaK2, KriteriaK3, KriteriaK4, KriteriaK5, KriteriaK6, KriteriaK7, KriteriaK8;
    
    private textLabel valueKriteriaK1, valueKriteriaK2, valueKriteriaK3, valueKriteriaK4, valueKriteriaK5,
            valueKriteriaK6, valueKriteriaK7, valueKriteriaK8;

    private textLabel valueIdAlternatif, valueProduk, valueScore, valueRank, valuePeriode, valueCalculation;

    private buttonCustom backBtn;
    private appIcons appIcons = new appIcons();
    private imageIcon backIcon = appIcons.getBackIconWhite(20, 20);

    public popUpRangking(mainFrame parentApp, dashboardAdminView parentView, int idRangking, int idNormalisation) {
        super();
        this.parentApp = parentApp;
        this.parentView = parentView;
        this.idRangking = idRangking;
        this.idNormalisation = idNormalisation;
        setSize(1100, 680);
        initComponent();
    }

    private void initComponent() {
        setLayout();
        setColor();
        setFont();
        setAction();
        setDetailRangking(idRangking, idNormalisation);

        add(headerLabel);
        add(idAlternatifLabel);
        add(produkLabel);
        add(scoreLabel);
        add(rankLabel);
        add(periodeLabel);

        add(valueIdAlternatif);
        add(valueProduk);
        add(valueScore);
        add(valueRank);
        add(valuePeriode);

        add(normalisationLabel);

        add(k1Label);
        add(k2Label);
        add(k3Label);
        add(k4Label);
        add(k5Label);
        add(k6Label);
        add(k7Label);
        add(k8Label);

        add(valueK1);
        add(valueK2);
        add(valueK3);
        add(valueK4);
        add(valueK5);
        add(valueK6);
        add(valueK7);
        add(valueK8);

        add(bobotKriteriaLabel);

        add(KriteriaK1);
        add(KriteriaK2);
        add(KriteriaK3);
        add(KriteriaK4);
        add(KriteriaK5);
        add(KriteriaK6);
        add(KriteriaK7);
        add(KriteriaK8);

        add(valueKriteriaK1);
        add(valueKriteriaK2);
        add(valueKriteriaK3);
        add(valueKriteriaK4);
        add(valueKriteriaK5);
        add(valueKriteriaK6);
        add(valueKriteriaK7);
        add(valueKriteriaK8);

        add(tipeKriteriaLabel);
                
        add(tipeKriteriaK1);
        add(tipeKriteriaK2);
        add(tipeKriteriaK3);
        add(tipeKriteriaK4);
        add(tipeKriteriaK5);
        add(tipeKriteriaK6);
        add(tipeKriteriaK7);
        add(tipeKriteriaK8);

        add(calculationLabel);
        add(valueCalculation);

        add(headerLine);
        add(normalisationLine);
        add(tipeKriteriaLine);
        add(calculationLine);
        add(fouterLine);

        add(backBtn);

        setVisible(true);
    }

    private void setLayout() {
        headerLabel = new textLabel("Detail Rangking", 60, 20, 800, 50);

        int panelHight = 750;
        int marginY = 320;
        int quantityY = 5;

        int marginYLabel = panelHight - (marginY * 2);
        int marginYValue = marginYLabel / (quantityY - 1);

        int Y1 = 80;
        int Y2 = Y1 + marginYValue;
        int Y3 = Y2 + marginYValue;
        int Y4 = Y3 + marginYValue;
        int Y5 = Y4 + marginYValue;

        idAlternatifLabel = new textLabel("ID Alternatif", 60, Y1, 200, 30);
        produkLabel = new textLabel("Produk", 60, Y2, 200, 30);
        scoreLabel = new textLabel("Score", 60, Y3, 200, 30);
        rankLabel = new textLabel("Rank", 60, Y4, 200, 30);
        periodeLabel = new textLabel("Periode", 60, Y5, 200, 30);

        valueIdAlternatif = new textLabel("Value", 300, Y1, 200, 30);
        valueProduk = new textLabel("Value", 300, Y2, 200, 30);
        valueScore = new textLabel("Value", 300, Y3, 200, 30);
        valueRank = new textLabel("Value", 300, Y4, 200, 30);
        valuePeriode = new textLabel("Value", 300, Y5, 200, 30);

        int panelWidth = 940;
        int margin = 75;
        int quantity = 8;

        int marginLabel = panelWidth - (margin * 2);
        int marginValue = marginLabel / (quantity - 1);

        int x1 = 180;
        int x2 = x1 + marginValue;
        int x3 = x2 + marginValue;
        int x4 = x3 + marginValue;
        int x5 = x4 + marginValue;
        int x6 = x5 + marginValue;
        int x7 = x6 + marginValue;
        int x8 = x7 + marginValue;

        normalisationLabel = new textLabel("Hasil Pehitungan Normalisasai : ", 60, 240, 800, 30);

        k1Label = new textLabel("K1",x1, 270, 200, 30);
        k2Label = new textLabel("K2",x2, 270, 200, 30);
        k3Label = new textLabel("K3",x3, 270, 200, 30);
        k4Label = new textLabel("K4",x4, 270, 200, 30);
        k5Label = new textLabel("K5",x5, 270, 200, 30);
        k6Label = new textLabel("K6",x6, 270, 200, 30);
        k7Label = new textLabel("K7",x7, 270, 200, 30);
        k8Label = new textLabel("K8", x8, 270, 200, 30);
        
        valueK1 = new textLabel("value", x1, 300, 200, 30);
        valueK2 = new textLabel("value", x2, 300, 200, 30);
        valueK3 = new textLabel("value", x3, 300, 200, 30);
        valueK4 = new textLabel("value", x4, 300, 200, 30);
        valueK5 = new textLabel("value", x5, 300, 200, 30);
        valueK6 = new textLabel("value", x6, 300, 200, 30);
        valueK7 = new textLabel("value", x7, 300, 200, 30);
        valueK8 = new textLabel("value", x8, 300, 200, 30);

        bobotKriteriaLabel = new textLabel("Hasil Normalisasi Kriteria : ", 60, 350, 800, 30);

        KriteriaK1 = new textLabel("K1", x1, 380, 200, 30);
        KriteriaK2 = new textLabel("K2", x2, 380, 200, 30);
        KriteriaK3 = new textLabel("K3", x3, 380, 200, 30);
        KriteriaK4 = new textLabel("K4", x4, 380, 200, 30);
        KriteriaK5 = new textLabel("K5", x5, 380, 200, 30);
        KriteriaK6 = new textLabel("K6", x6, 380, 200, 30);
        KriteriaK7 = new textLabel("K7", x7, 380, 200, 30);
        KriteriaK8 = new textLabel("K8", x8, 380, 200, 30);

        valueKriteriaK1 = new textLabel("K1", x1, 410, 200, 30);
        valueKriteriaK2 = new textLabel("K2", x2, 410, 200, 30);
        valueKriteriaK3 = new textLabel("K3", x3, 410, 200, 30);
        valueKriteriaK4 = new textLabel("K4", x4, 410, 200, 30);
        valueKriteriaK5 = new textLabel("K5", x5, 410, 200, 30);
        valueKriteriaK6 = new textLabel("K6", x6, 410, 200, 30);
        valueKriteriaK7 = new textLabel("K7", x7, 410, 200, 30);
        valueKriteriaK8 = new textLabel("K8", x8, 410, 200, 30);

        tipeKriteriaK1 = new textLabel("K1", x1, 440, 200, 30);
        tipeKriteriaK2 = new textLabel("K2", x2, 440, 200, 30);
        tipeKriteriaK3 = new textLabel("K3", x3, 440, 200, 30);
        tipeKriteriaK4 = new textLabel("K4", x4, 440, 200, 30);
        tipeKriteriaK5 = new textLabel("K5", x5, 440, 200, 30);
        tipeKriteriaK6 = new textLabel("K6", x6, 440, 200, 30);
        tipeKriteriaK7 = new textLabel("K7", x7, 440, 200, 30);
        tipeKriteriaK8 = new textLabel("K8", x8, 440, 200, 30);

        tipeKriteriaLabel = new textLabel("Tipe Kriteria : ", 60, 440, 300, 30);

        calculationLabel = new textLabel("Perhitungan", 60, 490, 200, 30);
        valueCalculation = new textLabel("Value", 60, 520, 1000, 30);

        headerLine = new panelRounded(60, 70, 970, 5, 10,10);
        normalisationLine = new panelRounded(60, 230, 970, 5, 10, 10);
        tipeKriteriaLine = new panelRounded(60, 340, 970, 5, 10, 10);
        calculationLine = new panelRounded(60, 480, 970, 5, 10, 10);
        fouterLine = new panelRounded(60, 560, 970, 5, 10, 10);

        backBtn = new buttonCustom("Kembali", 240, 600, 600, 40, 10);

        backBtn.setIcon(backIcon);
    }

    private void setColor() {
        headerLabel.setForeground(color.BLACK);
       
        idAlternatifLabel.setForeground(color.BLACK);
        produkLabel.setForeground(color.BLACK);
        scoreLabel.setForeground(color.BLACK);
        rankLabel.setForeground(color.BLACK);
        periodeLabel.setForeground(color.BLACK);
        calculationLabel.setForeground(color.BLACK);
        valueIdAlternatif.setForeground(color.BLACK);
        valueProduk.setForeground(color.BLACK);
        valueScore.setForeground(color.BLACK);
        valueRank.setForeground(color.BLACK);
        valuePeriode.setForeground(color.BLACK);
        valueCalculation.setForeground(color.BLACK);

        normalisationLabel.setForeground(color.BLACK);

        k1Label.setForeground(color.BLACK);
        k2Label.setForeground(color.BLACK);
        k2Label.setForeground(color.BLACK);
        k3Label.setForeground(color.BLACK);
        k4Label.setForeground(color.BLACK);
        k5Label.setForeground(color.BLACK);
        k6Label.setForeground(color.BLACK);
        k7Label.setForeground(color.BLACK);
        k8Label.setForeground(color.BLACK);

        valueK1.setForeground(color.BLACK);
        valueK2.setForeground(color.BLACK);
        valueK3.setForeground(color.BLACK);
        valueK4.setForeground(color.BLACK);
        valueK5.setForeground(color.BLACK);
        valueK6.setForeground(color.BLACK);
        valueK7.setForeground(color.BLACK);
        valueK8.setForeground(color.BLACK);

        bobotKriteriaLabel.setForeground(color.BLACK);

        KriteriaK1.setForeground(color.BLACK);
        KriteriaK2.setForeground(color.BLACK);
        KriteriaK3.setForeground(color.BLACK);
        KriteriaK4.setForeground(color.BLACK);
        KriteriaK5.setForeground(color.BLACK);
        KriteriaK6.setForeground(color.BLACK);
        KriteriaK7.setForeground(color.BLACK);
        KriteriaK8.setForeground(color.BLACK);

        valueKriteriaK1.setForeground(color.BLACK);
        valueKriteriaK2.setForeground(color.BLACK);
        valueKriteriaK3.setForeground(color.BLACK);
        valueKriteriaK4.setForeground(color.BLACK);
        valueKriteriaK5.setForeground(color.BLACK);
        valueKriteriaK6.setForeground(color.BLACK);
        valueKriteriaK7.setForeground(color.BLACK);
        valueKriteriaK8.setForeground(color.BLACK);

        tipeKriteriaK1.setForeground(color.BLACK);
        tipeKriteriaK2.setForeground(color.BLACK);
        tipeKriteriaK3.setForeground(color.BLACK);
        tipeKriteriaK4.setForeground(color.BLACK);
        tipeKriteriaK5.setForeground(color.BLACK);
        tipeKriteriaK6.setForeground(color.BLACK);
        tipeKriteriaK7.setForeground(color.BLACK);
        tipeKriteriaK8.setForeground(color.BLACK);

        tipeKriteriaLabel.setForeground(color.BLACK);

        headerLine.setBackground(color.DARKGREEN);
        normalisationLine.setBackground(color.DARKGREEN);
        tipeKriteriaLine.setBackground(color.DARKGREEN);
        calculationLine.setBackground(color.DARKGREEN);
        fouterLine.setBackground(color.DARKGREEN);
    }

    private void setFont() {
        headerLabel.setFont(fontStyle.getFont(fontStyle.FontStyle.EXTRABOLD, 20f));

        idAlternatifLabel.setFont(fontStyle.getFont(fontStyle.FontStyle.BOLD, 14f));
        produkLabel.setFont(fontStyle.getFont(fontStyle.FontStyle.BOLD, 14f));
        scoreLabel.setFont(fontStyle.getFont(fontStyle.FontStyle.BOLD, 14f));
        rankLabel.setFont(fontStyle.getFont(fontStyle.FontStyle.BOLD, 14f));
        periodeLabel.setFont(fontStyle.getFont(fontStyle.FontStyle.BOLD, 14f));

        valueIdAlternatif.setFont(fontStyle.getFont(fontStyle.FontStyle.SEMIBOLD, 14f));
        valueProduk.setFont(fontStyle.getFont(fontStyle.FontStyle.SEMIBOLD, 14f));
        valueScore.setFont(fontStyle.getFont(fontStyle.FontStyle.SEMIBOLD, 14f));
        valueRank.setFont(fontStyle.getFont(fontStyle.FontStyle.SEMIBOLD, 14f));
        valuePeriode.setFont(fontStyle.getFont(fontStyle.FontStyle.SEMIBOLD, 14f));

        calculationLabel.setFont(fontStyle.getFont(fontStyle.FontStyle.BOLD, 14f));
        valueCalculation.setFont(fontStyle.getFont(fontStyle.FontStyle.SEMIBOLD, 14f));

        normalisationLabel.setFont(fontStyle.getFont(fontStyle.FontStyle.BOLD, 14f));

        k1Label.setFont(fontStyle.getFont(fontStyle.FontStyle.BOLD, 14f));
        k2Label.setFont(fontStyle.getFont(fontStyle.FontStyle.BOLD, 14f));
        k2Label.setFont(fontStyle.getFont(fontStyle.FontStyle.BOLD, 14f));
        k3Label.setFont(fontStyle.getFont(fontStyle.FontStyle.BOLD, 14f));
        k4Label.setFont(fontStyle.getFont(fontStyle.FontStyle.BOLD, 14f));
        k5Label.setFont(fontStyle.getFont(fontStyle.FontStyle.BOLD, 14f));
        k6Label.setFont(fontStyle.getFont(fontStyle.FontStyle.BOLD, 14f));
        k7Label.setFont(fontStyle.getFont(fontStyle.FontStyle.BOLD, 14f));
        k8Label.setFont(fontStyle.getFont(fontStyle.FontStyle.BOLD, 14f));

        valueK1.setFont(fontStyle.getFont(fontStyle.FontStyle.SEMIBOLD, 14f));
        valueK2.setFont(fontStyle.getFont(fontStyle.FontStyle.SEMIBOLD, 14f));
        valueK3.setFont(fontStyle.getFont(fontStyle.FontStyle.SEMIBOLD, 14f));
        valueK4.setFont(fontStyle.getFont(fontStyle.FontStyle.SEMIBOLD, 14f));
        valueK5.setFont(fontStyle.getFont(fontStyle.FontStyle.SEMIBOLD, 14f));
        valueK6.setFont(fontStyle.getFont(fontStyle.FontStyle.SEMIBOLD, 14f));
        valueK7.setFont(fontStyle.getFont(fontStyle.FontStyle.SEMIBOLD, 14f));
        valueK8.setFont(fontStyle.getFont(fontStyle.FontStyle.SEMIBOLD, 14f));

        bobotKriteriaLabel.setFont(fontStyle.getFont(fontStyle.FontStyle.BOLD, 14f));

        KriteriaK1.setFont(fontStyle.getFont(fontStyle.FontStyle.BOLD, 14f));
        KriteriaK2.setFont(fontStyle.getFont(fontStyle.FontStyle.BOLD, 14f));
        KriteriaK3.setFont(fontStyle.getFont(fontStyle.FontStyle.BOLD, 14f));
        KriteriaK4.setFont(fontStyle.getFont(fontStyle.FontStyle.BOLD, 14f));
        KriteriaK5.setFont(fontStyle.getFont(fontStyle.FontStyle.BOLD, 14f));
        KriteriaK6.setFont(fontStyle.getFont(fontStyle.FontStyle.BOLD, 14f));
        KriteriaK7.setFont(fontStyle.getFont(fontStyle.FontStyle.BOLD, 14f));
        KriteriaK8.setFont(fontStyle.getFont(fontStyle.FontStyle.BOLD, 14f));

        valueKriteriaK1.setFont(fontStyle.getFont(fontStyle.FontStyle.SEMIBOLD, 14f));
        valueKriteriaK2.setFont(fontStyle.getFont(fontStyle.FontStyle.SEMIBOLD, 14f));
        valueKriteriaK3.setFont(fontStyle.getFont(fontStyle.FontStyle.SEMIBOLD, 14f));
        valueKriteriaK4.setFont(fontStyle.getFont(fontStyle.FontStyle.SEMIBOLD, 14f));
        valueKriteriaK5.setFont(fontStyle.getFont(fontStyle.FontStyle.SEMIBOLD, 14f));
        valueKriteriaK6.setFont(fontStyle.getFont(fontStyle.FontStyle.SEMIBOLD, 14f));
        valueKriteriaK7.setFont(fontStyle.getFont(fontStyle.FontStyle.SEMIBOLD, 14f));
        valueKriteriaK8.setFont(fontStyle.getFont(fontStyle.FontStyle.SEMIBOLD, 14f));

        tipeKriteriaK1.setFont(fontStyle.getFont(fontStyle.FontStyle.BOLD, 14f));
        tipeKriteriaK2.setFont(fontStyle.getFont(fontStyle.FontStyle.BOLD, 14f));
        tipeKriteriaK3.setFont(fontStyle.getFont(fontStyle.FontStyle.BOLD, 14f));
        tipeKriteriaK4.setFont(fontStyle.getFont(fontStyle.FontStyle.BOLD, 14f));
        tipeKriteriaK5.setFont(fontStyle.getFont(fontStyle.FontStyle.BOLD, 14f));
        tipeKriteriaK6.setFont(fontStyle.getFont(fontStyle.FontStyle.BOLD, 14f));
        tipeKriteriaK7.setFont(fontStyle.getFont(fontStyle.FontStyle.BOLD, 14f));
        tipeKriteriaK8.setFont(fontStyle.getFont(fontStyle.FontStyle.BOLD, 14f));

        tipeKriteriaLabel.setFont(fontStyle.getFont(fontStyle.FontStyle.BOLD, 14f));

    }
    
    private String format(double value) {
        return String.format("%.3f", value);
    }

    private String hitungRanking(double[] bobot, double[] normalisasi, double score) {

        StringBuilder rumus = new StringBuilder();

        for (int i = 0; i < bobot.length && i < normalisasi.length; i++) {

            if (i > 0)
                rumus.append(" + ");

            rumus.append("(")
                    .append(format(bobot[i]))
                    .append(" × ")
                    .append(format(normalisasi[i]))
                    .append(")");
        }

        rumus.append(" = ").append(format(score));

        return rumus.toString();
    }
    
    private void setDetailRangking(int idRangking, int idNormalisation) {

        dataRangking data = loadDataRangking.getDetailRangking(idRangking);

        if (data != null) {

            double[] normalisasi = data.getNormalisasi();
            double[] bobot = data.getBobot();

            valueIdAlternatif.setText("DK" + data.getIdAlternatif());
            valueProduk.setText(data.getProduct());
            valueScore.setText(format(data.getScore()));
            valueRank.setText(String.valueOf(data.getRank()));
            valuePeriode.setText(data.getPeriode());

            valueCalculation.setText(hitungRanking(bobot, normalisasi, data.getScore()));
        }

        dataNormalisation dataNormalisation = loadDataNormalisation.getDetailNormalisation(idNormalisation);

        valueK1.setText(format(dataNormalisation.getK1()));
        valueK2.setText(format(dataNormalisation.getK2()));
        valueK3.setText(format(dataNormalisation.getK3()));
        valueK4.setText(format(dataNormalisation.getK4()));
        valueK5.setText(format(dataNormalisation.getK5()));
        valueK6.setText(format(dataNormalisation.getK6()));
        valueK7.setText(format(dataNormalisation.getK7()));
        valueK8.setText(format(dataNormalisation.getK8()));

        textLabel[] kriteriaLabels = {
                tipeKriteriaK1,
                tipeKriteriaK2,
                tipeKriteriaK3,
                tipeKriteriaK4,
                tipeKriteriaK5,
                tipeKriteriaK6,
                tipeKriteriaK7,
                tipeKriteriaK8
        };

        List<dataBobotKriteria> listKriteria = loadDataKriteria.getAllDataKriteria();
        for (int i = 0; i < listKriteria.size(); i++) {
            kriteriaLabels[i].setText(listKriteria.get(i).getType());
        }

        textLabel[] valueLabels = {
                valueKriteriaK1,
                valueKriteriaK2,
                valueKriteriaK3,
                valueKriteriaK4,
                valueKriteriaK5,
                valueKriteriaK6,
                valueKriteriaK7,
                valueKriteriaK8
        };

        List<Double> normalisasiList = loadDataKriteria.getNormalisasiBobotList();

        for (int i = 0; i < valueLabels.length; i++) {
            Double value = (i < normalisasiList.size()) ? normalisasiList.get(i) : null;
            valueLabels[i].setText(value != null ? format(value) : "0.000");
        }
    }
    
    private void setAction() {
        backBtn.addActionListener(new java.awt.event.ActionListener() {
            @Override
            public void actionPerformed(java.awt.event.ActionEvent ae) {
                parentApp.hideGlassDashboardPanel();
            }
        });
    }
}
    
