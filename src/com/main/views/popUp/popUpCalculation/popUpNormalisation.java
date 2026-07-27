package com.main.views.popUp.popUpCalculation;

import com.main.components.*;
import com.main.components.panelApps.popUpPanel;
import com.main.routes.dashboardAdminView;
import com.main.routes.mainFrame;
import com.main.models.entity.dataNormalisation;
import com.main.models.normalisation.loadDataNormalisation;


public class popUpNormalisation extends popUpPanel {

    private mainFrame parentApp;

    private dashboardAdminView parentView;

    private int idNormalisation;

    private panelRounded headerLine, titleLine, resultLine, minLine, calculationLine, contentPanel, fouterLine;

    private scrollPane scrollContent;

    private textLabel headerLabel;

    private textLabel idAlternatifLabel, produkLabel, k1Label, k2Label, k3Label, k4Label, k5Label, k6Label, k7Label,
            k8Label;

    private textLabel maxResult, minResult, calculationResult;

    private textLabel resultK1Label, resultK2Label, resultK3Label, resultK4Label, resultK5Label, resultK6Label, resultK7Label,
            resultK8Label;

    private textLabel resultK1, resultK2, resultK3, resultK4, resultK5, resultK6, resultK7, resultK8;

    private textLabel maxK1Label, maxK2Label, maxK3Label, maxK4Label, maxK5Label, maxK6Label, maxK7Label, maxK8Label;

    private textLabel maxK1, maxK2, maxK3, maxK4, maxK5, maxK6, maxK7, maxK8;

    private textLabel minK1Label, minK2Label, minK3Label, minK4Label, minK5Label, minK6Label, minK7Label, minK8Label;

    private textLabel minK1, minK2, minK3, minK4, minK5, minK6, minK7, minK8;

    private textLabel valueIdAlternatif, valueProduk, valueK1, valueK2, valueK3, valueK4, valueK5, valueK6, valueK7,
            valueK8;

    private buttonCustom backBtn;
    private appIcons appIcons = new appIcons();
    private imageIcon backIcon = appIcons.getBackIconWhite(20, 20);

    public popUpNormalisation(mainFrame parentApp, dashboardAdminView parentView, int idNormalisation) {
        super();
        this.parentApp = parentApp;
        this.parentView = parentView;
        this.idNormalisation = idNormalisation;
        System.out.println("[DEBUG] popUpNormalisation: idNormalisation = " + idNormalisation);
        setSize(820, 750);
        initComponent();
    }

    private void initComponent() {
        setLayout();
        setColor();
        setFont();
        setAction();
        setDetailNormalisation(idNormalisation);

        add(headerLabel);

        contentPanel.add(idAlternatifLabel);
        contentPanel.add(produkLabel);

        contentPanel.add(maxResult);
        contentPanel.add(minResult);
        contentPanel.add(calculationResult);

        contentPanel.add(resultK1Label);
        contentPanel.add(resultK2Label);
        contentPanel.add(resultK3Label);
        contentPanel.add(resultK4Label);
        contentPanel.add(resultK5Label);
        contentPanel.add(resultK6Label);
        contentPanel.add(resultK7Label);
        contentPanel.add(resultK8Label);

        contentPanel.add(resultK1);
        contentPanel.add(resultK2);
        contentPanel.add(resultK3);
        contentPanel.add(resultK4);
        contentPanel.add(resultK5);
        contentPanel.add(resultK6);
        contentPanel.add(resultK7);
        contentPanel.add(resultK8);

        contentPanel.add(maxK1Label);
        contentPanel.add(maxK2Label);
        contentPanel.add(maxK3Label);
        contentPanel.add(maxK4Label);
        contentPanel.add(maxK5Label);
        contentPanel.add(maxK6Label);
        contentPanel.add(maxK7Label);
        contentPanel.add(maxK8Label);

        contentPanel.add(maxK1);
        contentPanel.add(maxK2);
        contentPanel.add(maxK3);
        contentPanel.add(maxK4);
        contentPanel.add(maxK5);
        contentPanel.add(maxK6);
        contentPanel.add(maxK7);
        contentPanel.add(maxK8);

        contentPanel.add(minK1Label);
        contentPanel.add(minK2Label);
        contentPanel.add(minK3Label);
        contentPanel.add(minK4Label);
        contentPanel.add(minK5Label);
        contentPanel.add(minK6Label);
        contentPanel.add(minK7Label);
        contentPanel.add(minK8Label);

        contentPanel.add(minK1);
        contentPanel.add(minK2);
        contentPanel.add(minK3);
        contentPanel.add(minK4);
        contentPanel.add(minK5);
        contentPanel.add(minK6);
        contentPanel.add(minK7);
        contentPanel.add(minK8);

        contentPanel.add(k1Label);
        contentPanel.add(k2Label);
        contentPanel.add(k3Label);
        contentPanel.add(k4Label);
        contentPanel.add(k5Label);
        contentPanel.add(k6Label);
        contentPanel.add(k7Label);
        contentPanel.add(k8Label);

        contentPanel.add(valueIdAlternatif);
        contentPanel.add(valueProduk);

        contentPanel.add(valueK1);
        contentPanel.add(valueK2);
        contentPanel.add(valueK3);
        contentPanel.add(valueK4);
        contentPanel.add(valueK5);
        contentPanel.add(valueK6);
        contentPanel.add(valueK7);
        contentPanel.add(valueK8);

        contentPanel.add(headerLine);
        contentPanel.add(titleLine);
        contentPanel.add(resultLine);
        contentPanel.add(minLine);
        contentPanel.add(calculationLine);
        contentPanel.add(fouterLine);

        add(scrollContent);
        add(backBtn);
        
        setVisible(true);
    }
    
    private void setLayout() {
        headerLabel = new textLabel("Perhitungan Normalisasi", 60, 20, 800, 30);

        idAlternatifLabel = new textLabel("ID Alternatif", 60, 10, 200, 30);
        produkLabel = new textLabel("Produk", 60, 40, 200, 30);

        valueIdAlternatif = new textLabel( "Value", 250, 10, 800, 30);
        valueProduk = new textLabel("Value", 250, 40, 800, 30);

        int panelWidth = 780;
        int margin = 60;
        int quantity = 8;

        int marginLabel = panelWidth - (margin * 2);
        int marginValue = marginLabel / (quantity - 1);

        int x1 = 60;
        int x2 = x1 + marginValue;
        int x3 = x2 + marginValue;
        int x4 = x3 + marginValue;
        int x5 = x4 + marginValue;
        int x6 = x5 + marginValue;
        int x7 = x6 + marginValue;
        int x8 = x7 + marginValue;

        int marginMax = 130;
        int quantityMax = 4;

        int marginMaxLabel = panelWidth - (marginMax * 2);
        int marginMaxValue = marginMaxLabel / (quantityMax - 1);

        int maxX1 = 140;
        int maxX2 = maxX1 + marginMaxValue;
        int maxX3 = maxX2 + marginMaxValue;
        int maxX4 = maxX3 + marginMaxValue;

        int panelHight = 750;
        int marginCalculation = 240;
        int quantityCalculation = 8;

        int marginCalculationLabel = panelHight - (marginCalculation * 2);
        int marginCalculationValue = marginCalculationLabel / (quantityCalculation - 1);

        int calculationK1 = 460;
        int calculationK2 = calculationK1 + marginCalculationValue;
        int calculationK3 = calculationK2 + marginCalculationValue;
        int calculationK4 = calculationK3 + marginCalculationValue;
        int calculationK5 = calculationK4 + marginCalculationValue;
        int calculationK6 = calculationK5 + marginCalculationValue;
        int calculationK7 = calculationK6 + marginCalculationValue;
        int calculationK8 = calculationK7 + marginCalculationValue;

        maxResult = new textLabel("Max : ", 60, 200, 200, 30);
        minResult = new textLabel("Min : ", 60, 330, 200, 30);
        calculationResult = new textLabel("Hasil :", 60, 90, 200, 30);

        resultK1Label = new textLabel("K1",x1, 120, 200, 30);
        resultK2Label = new textLabel("K2",x2, 120, 200, 30);
        resultK3Label = new textLabel("K3",x3, 120, 200, 30);
        resultK4Label = new textLabel("K4",x4, 120, 200, 30);
        resultK5Label = new textLabel("K5",x5, 120, 200, 30);
        resultK6Label = new textLabel("K6",x6, 120, 200, 30);
        resultK7Label = new textLabel("K7",x7, 120, 200, 30);
        resultK8Label = new textLabel("K8", x8, 120, 200, 30);
        
        resultK1 = new textLabel("result", x1, 150, 200, 30);
        resultK2 = new textLabel("result", x2, 150, 200, 30);
        resultK3 = new textLabel("result", x3, 150, 200, 30);
        resultK4 = new textLabel("result", x4, 150, 200, 30);
        resultK5 = new textLabel("result", x5, 150, 200, 30);
        resultK6 = new textLabel("result", x6, 150, 200, 30);
        resultK7 = new textLabel("result", x7, 150, 200, 30);
        resultK8 = new textLabel("result", x8, 150, 200, 30);

        maxK1Label = new textLabel("K1", maxX1, 200, 200, 30);
        maxK2Label = new textLabel("K2", maxX2, 200, 200, 30);
        maxK3Label = new textLabel("K3", maxX3, 200, 200, 30);
        maxK4Label = new textLabel("K4", maxX4, 200, 200, 30);
        maxK5Label = new textLabel("K5", maxX1, 260, 200, 30);
        maxK6Label = new textLabel("K6", maxX2, 260, 200, 30);
        maxK7Label = new textLabel("K7", maxX3, 260, 200, 30);
        maxK8Label = new textLabel("K8", maxX4, 260, 200, 30);

        maxK1 = new textLabel("max", maxX1, 230, 200, 30);
        maxK2 = new textLabel("max", maxX2, 230, 200, 30);
        maxK3 = new textLabel("max", maxX3, 230, 200, 30);
        maxK4 = new textLabel("max", maxX4, 230, 200, 30);
        maxK5 = new textLabel("max", maxX1, 290, 200, 30);
        maxK6 = new textLabel("max", maxX2, 290, 200, 30);
        maxK7 = new textLabel("max", maxX3, 290, 200, 30);
        maxK8 = new textLabel("max", maxX4, 290, 200, 30);

        minK1Label = new textLabel("K1", maxX1, 330, 200, 30);
        minK2Label = new textLabel("K2", maxX2, 330, 200, 30);
        minK3Label = new textLabel("K3", maxX3, 330, 200, 30);
        minK4Label = new textLabel("K4", maxX4, 330, 200, 30);
        minK5Label = new textLabel("K5", maxX1, 390, 200, 30);
        minK6Label = new textLabel("K6", maxX2, 390, 200, 30);
        minK7Label = new textLabel("K7", maxX3, 390, 200, 30);
        minK8Label = new textLabel("K8", maxX4, 390, 200, 30);

        minK1 = new textLabel("min", maxX1, 360, 200, 30);
        minK2 = new textLabel("min", maxX2, 360, 200, 30);
        minK3 = new textLabel("min", maxX3, 360, 200, 30);
        minK4 = new textLabel("min", maxX4, 360, 200, 30);
        minK5 = new textLabel("min", maxX1, 420, 200, 30);
        minK6 = new textLabel("min", maxX2, 420, 200, 30);
        minK7 = new textLabel("min", maxX3, 420, 200, 30);
        minK8 = new textLabel("min", maxX4, 420, 200, 30);

        k1Label = new textLabel("K1", 60, calculationK1, 200, 30);
        k2Label = new textLabel("K2", 60, calculationK2, 200, 30);
        k3Label = new textLabel("K3", 60, calculationK3, 200, 30);
        k4Label = new textLabel("K4", 60, calculationK4, 200, 30);
        k5Label = new textLabel("K5", 60, calculationK5, 200, 30);
        k6Label = new textLabel("K6", 60, calculationK6, 200, 30);
        k7Label = new textLabel("K7", 60, calculationK7, 200, 30);
        k8Label = new textLabel("K8", 60, calculationK8, 200, 30);

        valueK1 = new textLabel("Value", 250, calculationK1, 800, 30);
        valueK2 = new textLabel("Value", 250, calculationK2, 800, 30);
        valueK3 = new textLabel("Value", 250, calculationK3, 800, 30);
        valueK4 = new textLabel("Value", 250, calculationK4, 800, 30);
        valueK5 = new textLabel("Value", 250, calculationK5, 800, 30);
        valueK6 = new textLabel("Value", 250, calculationK6, 800, 30);
        valueK7 = new textLabel("Value", 250, calculationK7, 800, 30);
        valueK8 = new textLabel("Value", 250, calculationK8, 800, 30);

        headerLine = new panelRounded(60, 0, 700, 5, 10,10);
        titleLine = new panelRounded(60, 80, 700, 5, 10,10);
        resultLine = new panelRounded(60, 190, 700, 5, 10, 10);
        minLine = new panelRounded(60, 320, 700, 5, 10, 10);
        calculationLine = new panelRounded(60, 450, 700, 5, 10, 10);
        fouterLine = new panelRounded(60, 760, 700, 5, 10, 10);
        contentPanel = new panelRounded(0, 0, 800, 800, 8, 8);

        scrollContent = new scrollPane(contentPanel, 0, 60, 800, 580);

        backBtn = new buttonCustom("Kembali", 110, 660, 600, 40, 10);

        backBtn.setIcon(backIcon);

    }

    private void setColor() {
        headerLabel.setForeground(color.BLACK);

        idAlternatifLabel.setForeground(color.BLACK);
        produkLabel.setForeground(color.BLACK);

        maxResult.setForeground(color.BLACK);
        minResult.setForeground(color.BLACK);
        calculationResult.setForeground(color.BLACK);

        resultK1Label.setForeground(color.BLACK);
        resultK2Label.setForeground(color.BLACK);
        resultK3Label.setForeground(color.BLACK);
        resultK4Label.setForeground(color.BLACK);
        resultK5Label.setForeground(color.BLACK);
        resultK6Label.setForeground(color.BLACK);
        resultK7Label.setForeground(color.BLACK);
        resultK8Label.setForeground(color.BLACK);

        resultK1.setForeground(color.BLACK);
        resultK2.setForeground(color.BLACK);
        resultK3.setForeground(color.BLACK);
        resultK4.setForeground(color.BLACK);
        resultK5.setForeground(color.BLACK);
        resultK6.setForeground(color.BLACK);
        resultK7.setForeground(color.BLACK);
        resultK8.setForeground(color.BLACK);

        maxK1Label.setForeground(color.BLACK);
        maxK2Label.setForeground(color.BLACK);
        maxK3Label.setForeground(color.BLACK);
        maxK4Label.setForeground(color.BLACK);
        maxK5Label.setForeground(color.BLACK);
        maxK6Label.setForeground(color.BLACK);
        maxK7Label.setForeground(color.BLACK);
        maxK8Label.setForeground(color.BLACK);

        maxK1.setForeground(color.BLACK);
        maxK2.setForeground(color.BLACK);
        maxK3.setForeground(color.BLACK);
        maxK4.setForeground(color.BLACK);
        maxK5.setForeground(color.BLACK);
        maxK6.setForeground(color.BLACK);
        maxK7.setForeground(color.BLACK);
        maxK8.setForeground(color.BLACK);

        minK1Label.setForeground(color.BLACK);
        minK2Label.setForeground(color.BLACK);
        minK3Label.setForeground(color.BLACK);
        minK4Label.setForeground(color.BLACK);
        minK5Label.setForeground(color.BLACK);
        minK6Label.setForeground(color.BLACK);
        minK7Label.setForeground(color.BLACK);
        minK8Label.setForeground(color.BLACK);

        minK1.setForeground(color.BLACK);
        minK2.setForeground(color.BLACK);
        minK3.setForeground(color.BLACK);
        minK4.setForeground(color.BLACK);
        minK5.setForeground(color.BLACK);
        minK6.setForeground(color.BLACK);
        minK7.setForeground(color.BLACK);
        minK8.setForeground(color.BLACK);

        k1Label.setForeground(color.BLACK);
        k2Label.setForeground(color.BLACK);
        k3Label.setForeground(color.BLACK);
        k4Label.setForeground(color.BLACK);
        k5Label.setForeground(color.BLACK);
        k6Label.setForeground(color.BLACK);
        k7Label.setForeground(color.BLACK);
        k8Label.setForeground(color.BLACK);

        valueIdAlternatif.setForeground(color.BLACK);
        valueProduk.setForeground(color.BLACK);
        valueK1.setForeground(color.BLACK);
        valueK2.setForeground(color.BLACK);
        valueK3.setForeground(color.BLACK);
        valueK4.setForeground(color.BLACK);
        valueK5.setForeground(color.BLACK);
        valueK6.setForeground(color.BLACK);
        valueK7.setForeground(color.BLACK);
        valueK8.setForeground(color.BLACK);

        headerLine.setBackground(color.DARKGREEN);
        titleLine.setBackground(color.DARKGREEN);
        resultLine.setBackground(color.DARKGREEN);
        minLine.setBackground(color.DARKGREEN);
        calculationLine.setBackground(color.DARKGREEN);
        contentPanel.setBackground(color.WHITE);
        scrollContent.setBackground(color.DARKGREY);
        fouterLine.setBackground(color.DARKGREEN);
    }

    private void setFont() {
        headerLabel.setFont(fontStyle.getFont(fontStyle.FontStyle.EXTRABOLD, 20f));

        idAlternatifLabel.setFont(fontStyle.getFont(fontStyle.FontStyle.SEMIBOLD, 14f));
        produkLabel.setFont(fontStyle.getFont(fontStyle.FontStyle.SEMIBOLD, 14f));

        maxResult.setFont(fontStyle.getFont(fontStyle.FontStyle.BOLD, 14f));
        minResult.setFont(fontStyle.getFont(fontStyle.FontStyle.BOLD, 14f));
        calculationResult.setFont(fontStyle.getFont(fontStyle.FontStyle.BOLD, 14f));

        resultK1Label.setFont(fontStyle.getFont(fontStyle.FontStyle.BOLD, 14f));
        resultK2Label.setFont(fontStyle.getFont(fontStyle.FontStyle.BOLD, 14f));
        resultK3Label.setFont(fontStyle.getFont(fontStyle.FontStyle.BOLD, 14f));
        resultK4Label.setFont(fontStyle.getFont(fontStyle.FontStyle.BOLD, 14f));
        resultK5Label.setFont(fontStyle.getFont(fontStyle.FontStyle.BOLD, 14f));
        resultK6Label.setFont(fontStyle.getFont(fontStyle.FontStyle.BOLD, 14f));
        resultK7Label.setFont(fontStyle.getFont(fontStyle.FontStyle.BOLD, 14f));
        resultK8Label.setFont(fontStyle.getFont(fontStyle.FontStyle.BOLD, 14f));

        resultK1.setFont(fontStyle.getFont(fontStyle.FontStyle.SEMIBOLD, 14f));
        resultK2.setFont(fontStyle.getFont(fontStyle.FontStyle.SEMIBOLD, 14f));
        resultK3.setFont(fontStyle.getFont(fontStyle.FontStyle.SEMIBOLD, 14f));
        resultK4.setFont(fontStyle.getFont(fontStyle.FontStyle.SEMIBOLD, 14f));
        resultK5.setFont(fontStyle.getFont(fontStyle.FontStyle.SEMIBOLD, 14f));
        resultK6.setFont(fontStyle.getFont(fontStyle.FontStyle.SEMIBOLD, 14f));
        resultK7.setFont(fontStyle.getFont(fontStyle.FontStyle.SEMIBOLD, 14f));
        resultK8.setFont(fontStyle.getFont(fontStyle.FontStyle.SEMIBOLD, 14f));

        maxK1Label.setFont(fontStyle.getFont(fontStyle.FontStyle.BOLD, 14f));
        maxK2Label.setFont(fontStyle.getFont(fontStyle.FontStyle.BOLD, 14f));
        maxK3Label.setFont(fontStyle.getFont(fontStyle.FontStyle.BOLD, 14f));
        maxK4Label.setFont(fontStyle.getFont(fontStyle.FontStyle.BOLD, 14f));
        maxK5Label.setFont(fontStyle.getFont(fontStyle.FontStyle.BOLD, 14f));
        maxK6Label.setFont(fontStyle.getFont(fontStyle.FontStyle.BOLD, 14f));
        maxK7Label.setFont(fontStyle.getFont(fontStyle.FontStyle.BOLD, 14f));
        maxK8Label.setFont(fontStyle.getFont(fontStyle.FontStyle.BOLD, 14f));

        maxK1.setFont(fontStyle.getFont(fontStyle.FontStyle.SEMIBOLD, 14f));
        maxK2.setFont(fontStyle.getFont(fontStyle.FontStyle.SEMIBOLD, 14f));
        maxK3.setFont(fontStyle.getFont(fontStyle.FontStyle.SEMIBOLD, 14f));
        maxK4.setFont(fontStyle.getFont(fontStyle.FontStyle.SEMIBOLD, 14f));
        maxK5.setFont(fontStyle.getFont(fontStyle.FontStyle.SEMIBOLD, 14f));
        maxK6.setFont(fontStyle.getFont(fontStyle.FontStyle.SEMIBOLD, 14f));
        maxK7.setFont(fontStyle.getFont(fontStyle.FontStyle.SEMIBOLD, 14f));
        maxK8.setFont(fontStyle.getFont(fontStyle.FontStyle.SEMIBOLD, 14f));

        minK1Label.setFont(fontStyle.getFont(fontStyle.FontStyle.BOLD, 14f));
        minK2Label.setFont(fontStyle.getFont(fontStyle.FontStyle.BOLD, 14f));
        minK3Label.setFont(fontStyle.getFont(fontStyle.FontStyle.BOLD, 14f));
        minK4Label.setFont(fontStyle.getFont(fontStyle.FontStyle.BOLD, 14f));
        minK5Label.setFont(fontStyle.getFont(fontStyle.FontStyle.BOLD, 14f));
        minK6Label.setFont(fontStyle.getFont(fontStyle.FontStyle.BOLD, 14f));
        minK7Label.setFont(fontStyle.getFont(fontStyle.FontStyle.BOLD, 14f));
        minK8Label.setFont(fontStyle.getFont(fontStyle.FontStyle.BOLD, 14f));

        minK1.setFont(fontStyle.getFont(fontStyle.FontStyle.SEMIBOLD, 14f));
        minK2.setFont(fontStyle.getFont(fontStyle.FontStyle.SEMIBOLD, 14f));
        minK3.setFont(fontStyle.getFont(fontStyle.FontStyle.SEMIBOLD, 14f));
        minK4.setFont(fontStyle.getFont(fontStyle.FontStyle.SEMIBOLD, 14f));
        minK5.setFont(fontStyle.getFont(fontStyle.FontStyle.SEMIBOLD, 14f));
        minK6.setFont(fontStyle.getFont(fontStyle.FontStyle.SEMIBOLD, 14f));
        minK7.setFont(fontStyle.getFont(fontStyle.FontStyle.SEMIBOLD, 14f));
        minK8.setFont(fontStyle.getFont(fontStyle.FontStyle.SEMIBOLD, 14f));

        k1Label.setFont(fontStyle.getFont(fontStyle.FontStyle.SEMIBOLD, 14f));
        k2Label.setFont(fontStyle.getFont(fontStyle.FontStyle.SEMIBOLD, 14f));
        k3Label.setFont(fontStyle.getFont(fontStyle.FontStyle.SEMIBOLD, 14f));
        k4Label.setFont(fontStyle.getFont(fontStyle.FontStyle.SEMIBOLD, 14f));
        k5Label.setFont(fontStyle.getFont(fontStyle.FontStyle.SEMIBOLD, 14f));
        k6Label.setFont(fontStyle.getFont(fontStyle.FontStyle.SEMIBOLD, 14f));
        k7Label.setFont(fontStyle.getFont(fontStyle.FontStyle.SEMIBOLD, 14f));
        k8Label.setFont(fontStyle.getFont(fontStyle.FontStyle.SEMIBOLD, 14f));

        valueIdAlternatif.setFont(fontStyle.getFont(fontStyle.FontStyle.SEMIBOLD, 14f));
        valueProduk.setFont(fontStyle.getFont(fontStyle.FontStyle.SEMIBOLD, 14f));
        valueK1.setFont(fontStyle.getFont(fontStyle.FontStyle.SEMIBOLD, 14f));
        valueK2.setFont(fontStyle.getFont(fontStyle.FontStyle.SEMIBOLD, 14f));
        valueK3.setFont(fontStyle.getFont(fontStyle.FontStyle.SEMIBOLD, 14f));
        valueK4.setFont(fontStyle.getFont(fontStyle.FontStyle.SEMIBOLD, 14f));
        valueK5.setFont(fontStyle.getFont(fontStyle.FontStyle.SEMIBOLD, 14f));
        valueK6.setFont(fontStyle.getFont(fontStyle.FontStyle.SEMIBOLD, 14f));
        valueK7.setFont(fontStyle.getFont(fontStyle.FontStyle.SEMIBOLD, 14f));
        valueK8.setFont(fontStyle.getFont(fontStyle.FontStyle.SEMIBOLD, 14f));
    }

    private String hitung(double val, double max, double min, String tipe, double hasil, int index) {

        boolean isInt = index < 5;

        if (tipe.equalsIgnoreCase("Benefit")) {
            return ": "
                    + (isInt ? formatInt(val) : format(val))
                    + " / "
                    + (isInt ? formatInt(max) : format(max))
                    + " = "
                    + (isInt ? formatInt(hasil) : format(hasil));
        } else {
            return ": "
                    + (isInt ? formatInt(min) : format(min))
                    + " / "
                    + (isInt ? formatInt(val) : format(val))
                    + " = "
                    + (isInt ? formatInt(hasil) : format(hasil));
        }
    }

    private String format(double value) {
        return String.format("%.3f", value);
    }
    
    private String formatInt(double value) {
        return String.format("%.0f", value);
    }

    public void setDetailNormalisation(int idNormalisation) {
        dataNormalisation data = loadDataNormalisation.getDetailNormalisation(idNormalisation);

        if (data != null) {

            double[] val = data.getVal();
            double[] max = data.getMax();
            double[] min = data.getMin();
            String[] tipe = data.getTipe();

            System.out.println("[DEBUG] tipe data :" + String.join(", ", tipe));

            valueIdAlternatif.setText(": " + "DK" + String.valueOf(data.getIdAlternatif()));
            valueProduk.setText(": " + data.getProduct());

            valueK1.setText(hitung(val[0], max[0], min[0], tipe[0], data.getK1(), 0));
            valueK2.setText(hitung(val[1], max[1], min[1], tipe[1], data.getK2(), 1));
            valueK3.setText(hitung(val[2], max[2], min[2], tipe[2], data.getK3(), 2));
            valueK4.setText(hitung(val[3], max[3], min[3], tipe[3], data.getK4(), 3));
            valueK5.setText(hitung(val[4], max[4], min[4], tipe[4], data.getK5(), 4));
            valueK6.setText(hitung(val[5], max[5], min[5], tipe[5], data.getK6(), 5));
            valueK7.setText(hitung(val[6], max[6], min[6], tipe[6], data.getK7(), 6));
            valueK8.setText(hitung(val[7], max[7], min[7], tipe[7], data.getK8(), 7));

            resultK1.setText(format(data.getK1()));
            resultK2.setText(format(data.getK2()));
            resultK3.setText(format(data.getK3()));
            resultK4.setText(format(data.getK4()));
            resultK5.setText(format(data.getK5()));
            resultK6.setText(format(data.getK6()));
            resultK7.setText(format(data.getK7()));
            resultK8.setText(format(data.getK8()));

            textLabel[] maxLabels = {
                    maxK1, maxK2, maxK3, maxK4,
                    maxK5, maxK6, maxK7, maxK8
            };

            double[] resultMax = data.getMax();

            for (int i = 0; i < max.length; i++) {
                if (i < 5) {
                    maxLabels[i].setText(formatInt(resultMax[i]));
                } else {
                    maxLabels[i].setText(format(resultMax[i]));
                }
            }

            textLabel[] minLabels = {
                    minK1, minK2, minK3, minK4,
                    minK5, minK6, minK7, minK8
            };

            double[] resultMin = data.getMin();

            for (int i = 0; i < max.length; i++) {
                if (i < 5) {
                    minLabels[i].setText(formatInt(resultMin[i]));
                } else {
                    minLabels[i].setText(format(resultMin[i]));
                }
            }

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
