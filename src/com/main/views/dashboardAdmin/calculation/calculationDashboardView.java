package com.main.views.dashboardAdmin.calculation;

import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.EnumSet;

import javax.swing.table.DefaultTableModel;

import com.main.components.*;
import com.main.components.panelApps.contentPanel;
import com.main.controller.actionButtonTable;
import com.main.models.alternatif.loadDataAlternatif;
import com.main.models.normalisation.loadDataNormalisation;
import com.main.models.rangking.loadDataRangking;
import com.main.routes.dashboardAdminView;

public class calculationDashboardView extends contentPanel {

    private dashboardAdminView parentView;
    private panelRounded headerPanel, navigationPanel, contentPanel, tablePanel;
    private textLabel headerLabel;
    private buttonCustom buttonAddBobot;
    private tableNoActionButton dataAlternatif;
    private tableActionButton dataNormalisation, dataRangking;
    private scrollTable scrollDataAlternatif, scrollDataNormalisation, scrollDataRangking;
    private linkLabel dataAlternatifLink, dataNormalisationLink, dataRangkingLink;

    private datePickerField dateField;
    private String selectedPriode = null;
    private SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");
    private String today = sdf.format(new Date());

    private appIcons appIcons = new appIcons();
    private imageIcon addIcon = appIcons.getAddIconWhite(20, 20);

    private String currentCalculation;

    private EnumSet<buttonType> buttonTypes = EnumSet.of(buttonType.DETAIL);

    private void setColor() {
        headerLabel.setForeground(color.BLACK);
        headerPanel.setBackground(color.WHITE);
        navigationPanel.setBackground(color.WHITE);
        contentPanel.setBackground(color.WHITE);
    }

    private void setFont() {
        headerLabel.setFont(fontStyle.getFont(fontStyle.FontStyle.BOLD, 30f));
        dataAlternatifLink.setLinkLabelFont(fontStyle.getFont(fontStyle.FontStyle.BOLD, 14f));
        dataNormalisationLink.setLinkLabelFont(fontStyle.getFont(fontStyle.FontStyle.BOLD, 14f));
        dataRangkingLink.setLinkLabelFont(fontStyle.getFont(fontStyle.FontStyle.BOLD, 14f));
    }

    public calculationDashboardView(dashboardAdminView parentView, String currentCalculation) {
        super();
        this.parentView = parentView;
        this.currentCalculation = currentCalculation;
        initContent();
    }

    private void loadViewByState() {
        switch (currentCalculation) {
            case "ALTERNATIF":
                showDataAlternatif();
                break;
            case "NORMALISATION":
                showDataNormalisation();
                break;
            case "RANGKING":
                showDataRangking();
                break;
        }
    }

    public String getCurrentCalculation() {
        return currentCalculation;
    }

    @Override
    public void initContent() {
        setLayout();
        setColor();
        setFont();
        setAction();
        loadViewByState();

        headerPanel.add(dateField);
        headerPanel.add(buttonAddBobot);

        navigationPanel.add(dataAlternatifLink);
        navigationPanel.add(dataNormalisationLink);
        navigationPanel.add(dataRangkingLink);

        contentPanel.add(tablePanel);

        add(headerLabel);
        add(headerPanel);
        add(navigationPanel);
        add(contentPanel);

        setVisible(true);
    }

    private void setLayout() {
        headerLabel = new textLabel("Data Perhitungan", 40, 0, 300, 80);
        headerPanel = new panelRounded(40, 80, 1210, 80, 10, 10);
        navigationPanel = new panelRounded(40, 180, 1210, 50, 10, 10);
        contentPanel = new panelRounded(40, 250, 1210, 380, 10, 10);
        tablePanel = new panelRounded(0, 0, 1210, 380, 0, 0);

        dateField = new datePickerField(40, 20, 300, 40, today);
        dateField.setSelectedDate(today);

        buttonAddBobot = new buttonCustom("     " + "Kriteria", 1040, 20, 120, 40, 10);
        buttonAddBobot.setIcon(addIcon);

        dataAlternatifLink = new linkLabel("Data Alternatif", 40, 10, 110, 30);
        dataNormalisationLink = new linkLabel("Data Normalisasi", 190, 10, 130, 30);
        dataRangkingLink = new linkLabel("Data Rangking", 360, 10, 110, 30);  

        dataAlternatif = new tableNoActionButton(loadDataAlternatif.getAllDataAlternatifByPeriode(selectedPriode));
        scrollDataAlternatif = new scrollTable(dataAlternatif, 0, 0, 1210, 380);

    }

    private void setAction() {

        buttonAddBobot.addActionListener(new java.awt.event.ActionListener() {
            @Override
            public void actionPerformed(java.awt.event.ActionEvent ae) {
                parentView.showDashboardBobotKriteria();
            }
        });

        dateField.getDatePicker().addActionListener(new java.awt.event.ActionListener() {
            @Override
            public void actionPerformed(java.awt.event.ActionEvent ae) {
                try {
                    String fullDate = dateField.getSelectedDate();
                    if (fullDate != null) {
                        Date parsedDate = new SimpleDateFormat("yyyy-MM-dd").parse(fullDate);
                        selectedPriode = new SimpleDateFormat("yyyy-MM-dd").format(parsedDate);
                        switch (currentCalculation) {
                            case "ALTERNATIF":
                                loadTableAlternatif(selectedPriode);
                                break;

                            case "NORMALISATION":
                                loadTableNormalisation(selectedPriode);
                                break;

                            case "RANGKING":
                                loadTableRangking(selectedPriode);
                                break;

                            default:
                                parentView.showFailedPopUp("Navigation tidak dikenali");
                                break;
                        }
                    } else {
                        parentView.showFailedPopUp("Pilih tanggal untuk melihat Data");
                    }
                } catch (Exception ex) {
                    ex.printStackTrace();
                }
            }
        });

        dataAlternatifLink.addMouseListener(new java.awt.event.MouseAdapter() {
            @Override
            public void mouseClicked(java.awt.event.MouseEvent me) {
                currentCalculation = "ALTERNATIF";
                showDataAlternatif();
            }
        });

        dataNormalisationLink.addMouseListener(new java.awt.event.MouseAdapter() {
            @Override
            public void mouseClicked(java.awt.event.MouseEvent me) {
                currentCalculation = "NORMALISATION";
                showDataNormalisation();
            }
        });

        dataRangkingLink.addMouseListener(new java.awt.event.MouseAdapter() {
            @Override
            public void mouseClicked(java.awt.event.MouseEvent me) {
                currentCalculation = "RANGKING";
                showDataRangking();
            }
        });

    }

    private void resetLinkLabel() {
        dataAlternatifLink.setForeground(color.DARKGREY);
        dataAlternatifLink.setLabelInActive();

        dataNormalisationLink.setForeground(color.DARKGREY);
        dataNormalisationLink.setLabelInActive();

        dataRangkingLink.setForeground(color.DARKGREY);
        dataRangkingLink.setLabelInActive();

    }

    private void showDataAlternatif() {
        resetLinkLabel();

        dataAlternatifLink.setForeground(color.DARKGREEN);
        dataAlternatifLink.setLabelActive();
        selectedPriode = getSelectedPriode();
        loadTableAlternatif(selectedPriode);

        setHeaderTableAlternatif();

    }

    private void showDataNormalisation() {
        resetLinkLabel();

        dataNormalisationLink.setForeground(color.DARKGREEN);
        dataNormalisationLink.setLabelActive();
        selectedPriode = getSelectedPriode();

        loadTableNormalisation(selectedPriode);

        setHeaderTableNormalisation();
    }

    private void showDataRangking() {
        resetLinkLabel();

        dataRangkingLink.setForeground(color.DARKGREEN);
        dataRangkingLink.setLabelActive();
        selectedPriode = getSelectedPriode();

        loadTableRangking(selectedPriode);

        setHeaderTableRangking();
    }



    private String getSelectedPriode() {
        try {
            String fullDate = dateField.getSelectedDate();

            if (fullDate == null || fullDate.trim().isEmpty()) {
                fullDate = today;
            }

            Date parsedDate = sdf.parse(fullDate);
            return sdf.format(parsedDate);

        } catch (Exception e) {
            e.printStackTrace();
            return today;
        }
    }

    private void loadTableAlternatif(String periode) {
        DefaultTableModel modelAlternatif;
        if (periode == null || periode.isEmpty()) {
            modelAlternatif = new DefaultTableModel();
        } else {
            modelAlternatif = loadDataAlternatif.getAllDataAlternatifByPeriode(periode);
        }

        dataAlternatif.setModel(modelAlternatif);

        if (dataAlternatif instanceof tableNoActionButton) {
            tableNoActionButton customTable = (tableNoActionButton) dataAlternatif;
            customTable.applyCustomStyle();
        }

        tablePanel.removeAll();
        tablePanel.add(scrollDataAlternatif);
        tablePanel.revalidate();
        tablePanel.repaint();

        setHeaderTableAlternatif();
    }

    private void loadTableNormalisation(String periode) {
        actionButtonTable actionButton = new actionButtonTable() {
            @Override
            public void onEdit(int row) {
                try {
                    // Not implemented
                System.out.println("Detail row: " + row);
                } catch (Exception e) {
                    e.printStackTrace();
                }
            }

            @Override
            public void onDelete(int row) {
                // Not implemented
                System.out.println("Detail row: " + row);
            }

            @Override
            public void onDetail(int row) {
                // Not implemented
                System.out.println("Detail row: " + row);

                try {
                    int selectedRow = dataNormalisation.getSelectedRow();
                    if (selectedRow != -1) {
                        String stringIdNormalisation = dataNormalisation.getValueAt(selectedRow, 0).toString();
                        int idNormalisation = Integer.parseInt(stringIdNormalisation.replaceAll("[^0-9]", ""));
                        parentView.showDetailNormalisationPopUp(idNormalisation);
                    }
                } catch (Exception e) {
                    e.printStackTrace();
                }

            }

            @Override
            public void onApprove(int row) {
                // Not implemented
                System.out.println("Detail row: " + row);
            }
        };

        dataNormalisation = new tableActionButton(loadDataNormalisation.getAllDataNormalisationByPeriode(periode), actionButton);

        int actionColumnIndex = 13;
        dataNormalisation.getColumnModel().getColumn(actionColumnIndex)
                .setCellRenderer(new buttonTableRenderer(buttonTypes));
        dataNormalisation.getColumnModel().getColumn(actionColumnIndex)
                .setCellEditor(new buttonTableEditor(actionButton, buttonTypes));

        scrollDataNormalisation = new scrollTable(dataNormalisation, 0, 0, 1210, 380);

        tablePanel.removeAll();
        tablePanel.add(scrollDataNormalisation);
        tablePanel.revalidate();
        tablePanel.repaint();

        setHeaderTableNormalisation();
    }

    private void loadTableRangking(String periode) {

         actionButtonTable actionButton = new actionButtonTable() {
            @Override
            public void onEdit(int row) {
                try {
                    // Not implemented
                System.out.println("Detail row: " + row);
                } catch (Exception e) {
                    e.printStackTrace();
                }
            }

            @Override
            public void onDelete(int row) {
                // Not implemented
                System.out.println("Detail row: " + row);
            }

            @Override
            public void onDetail(int row) {
                // Not implemented
                System.out.println("Detail row: " + row);
                try {
                    int selectedRow = dataRangking.getSelectedRow();
                    if (selectedRow != -1) {
                        String stringIdRangking = dataRangking.getValueAt(selectedRow, 0).toString();
                        String stringIdNormalisation = dataRangking.getValueAt(selectedRow, 1).toString();
                        int idRangking = Integer.parseInt(stringIdRangking.replaceAll("[^0-9]", ""));
                        int idNormalisation = Integer.parseInt(stringIdNormalisation.replaceAll("[^0-9]", ""));
                        parentView.showDetailRangkingPopUp(idRangking, idNormalisation);
                    }
                } catch (Exception e) {
                    e.printStackTrace();
                }
            }

            @Override
            public void onApprove(int row) {
                // Not implemented
                System.out.println("Detail row: " + row);
            }
        };

        dataRangking = new tableActionButton(loadDataRangking.getAllDataRangkingByPeriode(periode), actionButton);

        int actionColumnIndex = 7;
        dataRangking.getColumnModel().getColumn(actionColumnIndex)
                .setCellRenderer(new buttonTableRenderer(buttonTypes));
        dataRangking.getColumnModel().getColumn(actionColumnIndex)
                .setCellEditor(new buttonTableEditor(actionButton, buttonTypes));

        scrollDataRangking = new scrollTable(dataRangking, 0, 0, 1210, 380);


        tablePanel.removeAll();
        tablePanel.add(scrollDataRangking);
        tablePanel.revalidate();
        tablePanel.repaint();

        setHeaderTableRangking();
    }


    private void setHeaderTableAlternatif() {

        // Kolom 0: ID Alternatif
        dataAlternatif.getColumnModel().getColumn(0).setMinWidth(80);
        dataAlternatif.getColumnModel().getColumn(0).setMaxWidth(80);
        dataAlternatif.getColumnModel().getColumn(0).setWidth(80);

        // Kolom 1: ID Product (hidden)
        dataAlternatif.getColumnModel().getColumn(1).setMinWidth(0);
        dataAlternatif.getColumnModel().getColumn(1).setMaxWidth(0);
        dataAlternatif.getColumnModel().getColumn(1).setWidth(0);

        // Kolom 2: Nama Produk
        dataAlternatif.getColumnModel().getColumn(2).setMinWidth(200);
        dataAlternatif.getColumnModel().getColumn(2).setMaxWidth(200);
        dataAlternatif.getColumnModel().getColumn(2).setWidth(200);

        // Kolom 11: Periode (hidden)
        dataAlternatif.getColumnModel().getColumn(11).setMinWidth(0);
        dataAlternatif.getColumnModel().getColumn(11).setMaxWidth(0);
        dataAlternatif.getColumnModel().getColumn(11).setWidth(0);

        // Kolom 12: Last Update (hidden)
        dataAlternatif.getColumnModel().getColumn(12).setMinWidth(0);
        dataAlternatif.getColumnModel().getColumn(12).setMaxWidth(0);
        dataAlternatif.getColumnModel().getColumn(12).setWidth(0);

    }

    private void setHeaderTableNormalisation() {
        dataNormalisation.getColumnModel().getColumn(0).setMinWidth(0);
        dataNormalisation.getColumnModel().getColumn(0).setMaxWidth(0);
        dataNormalisation.getColumnModel().getColumn(0).setWidth(0);

        dataNormalisation.getColumnModel().getColumn(1).setMinWidth(80);
        dataNormalisation.getColumnModel().getColumn(1).setMaxWidth(80);
        dataNormalisation.getColumnModel().getColumn(1).setWidth(80);

        dataNormalisation.getColumnModel().getColumn(11).setMinWidth(0);
        dataNormalisation.getColumnModel().getColumn(11).setMaxWidth(0);
        dataNormalisation.getColumnModel().getColumn(11).setWidth(0);

        dataNormalisation.getColumnModel().getColumn(12).setMinWidth(0);
        dataNormalisation.getColumnModel().getColumn(12).setMaxWidth(0);
        dataNormalisation.getColumnModel().getColumn(12).setWidth(0);
    }

    private void setHeaderTableRangking() {
        dataRangking.getColumnModel().getColumn(0).setMinWidth(80);
        dataRangking.getColumnModel().getColumn(0).setMaxWidth(80);
        dataRangking.getColumnModel().getColumn(0).setWidth(80);

        dataRangking.getColumnModel().getColumn(1).setMinWidth(0);
        dataRangking.getColumnModel().getColumn(1).setMaxWidth(0);
        dataRangking.getColumnModel().getColumn(1).setWidth(0);

        dataRangking.getColumnModel().getColumn(6).setMinWidth(0);
        dataRangking.getColumnModel().getColumn(6).setMaxWidth(0);
        dataRangking.getColumnModel().getColumn(6).setWidth(0);
    }

}
