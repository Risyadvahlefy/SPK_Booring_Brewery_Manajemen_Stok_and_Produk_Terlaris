package com.main.views.dashboardAdmin.table;

import com.main.components.*;
import com.main.components.panelApps.contentPanel;
import com.main.models.entity.dataTable;
import com.main.routes.dashboardAdminView;
import com.main.services.authDataTable;

public class tableFormView extends contentPanel {

    private dashboardAdminView parentView;

    private textLabel headerLabel, numberLabel, capacityLabel, descriptionLabel;

    private textLabel numberEmptyLabel, capacityEmptyLabel, descriptionEmptyLabel;

    private textField numberField, capacityField;

    private textArea descriptionField;

    private panelRounded contentPanel;

    private buttonCustom buttonBack, buttonReset, buttonSave;

    private scrollPane scrollDescription;

    private authDataTable authData = new authDataTable();

    private int tableIdToEdit = -1;

    private appIcons appIcons = new appIcons();
    private imageIcon backIcon = appIcons.getBackIconWhite(20, 20);
    private imageIcon resetIcon = appIcons.getDeleteIconWhite(20, 20);
    private imageIcon saveIcon = appIcons.getSaveIconWhite(20, 20);

    public tableFormView(dashboardAdminView parentView) {
        super();
        this.parentView = parentView;
        initContent();
    }

    @Override
    public void initContent() {
        setPosition();
        setColor();
        setFont();
        handleButton();

        contentPanel.add(numberLabel);
        contentPanel.add(capacityLabel);
        contentPanel.add(descriptionLabel);

        contentPanel.add(numberField);
        contentPanel.add(capacityField);
        contentPanel.add(scrollDescription);

        contentPanel.add(buttonBack);
        contentPanel.add(buttonReset);
        contentPanel.add(buttonSave);

        add(headerLabel);
        add(contentPanel);

        setVisible(true);
    }

    private void setPosition() {
        contentPanel = new panelRounded(45, 80, 1210, 560, 10, 10);

        headerLabel = new textLabel("Input Data Meja", 45, 0, 400, 80);

        numberLabel = new textLabel("Nomor Meja", 55, 20, 300, 30);
        capacityLabel = new textLabel("Kapasitas", 630, 20, 300, 30);
        descriptionLabel = new textLabel("Deskripsi", 55, 125, 300, 30);

        numberEmptyLabel = new textLabel("Nomor tidak boleh kosong", 55, 88, 300, 25);
        capacityEmptyLabel = new textLabel("Kapasitas tidak boleh kosong", 630, 88, 300, 25);
        descriptionEmptyLabel = new textLabel("Deskripsi tidak boleh kosong", 55, 408, 400, 25);

        numberField = new textField(55, 55, 525, 10);
        capacityField = new textField(630, 55, 525, 10);
        descriptionField = new textArea(55, 160, 1100, 240, 10);

        numberField.setPlaceholder("Masukan nomor meja");
        capacityField.setPlaceholder("Masukan kapasitas meja");
        descriptionField.setPlaceholder("Masukan deskripsi meja");

        buttonBack = new buttonCustom("    " + "Kembali", 55, 480, 140, 40, 10);
        buttonReset = new buttonCustom("    " + "Hapus", 855, 480, 140, 40, 10);
        buttonSave = new buttonCustom("    " + "Simpan", 1015, 480, 140, 40, 10);

        buttonBack.setIcon(backIcon);
        buttonReset.setIcon(resetIcon);
        buttonSave.setIcon(saveIcon);

        scrollDescription = new scrollPane(descriptionField, 55, 160, 1100, 240);
    }

    private void setColor() {
        contentPanel.setBackground(color.WHITE);
        headerLabel.setForeground(color.BLACK);

        numberLabel.setForeground(color.BLACK);
        capacityLabel.setForeground(color.BLACK);
        descriptionLabel.setForeground(color.BLACK);

        numberEmptyLabel.setForeground(color.RED);
        capacityEmptyLabel.setForeground(color.RED);
        descriptionEmptyLabel.setForeground(color.RED);
    }

    private void setFont() {
        headerLabel.setFont(fontStyle.getFont(fontStyle.FontStyle.BOLD, 30f));

        numberLabel.setFont(fontStyle.getFont(fontStyle.FontStyle.SEMIBOLD, 18f));
        capacityLabel.setFont(fontStyle.getFont(fontStyle.FontStyle.SEMIBOLD, 18f));
        descriptionLabel.setFont(fontStyle.getFont(fontStyle.FontStyle.SEMIBOLD, 18f));

        numberEmptyLabel.setFont(fontStyle.getFont(fontStyle.FontStyle.SEMIBOLD, 10f));
        capacityEmptyLabel.setFont(fontStyle.getFont(fontStyle.FontStyle.SEMIBOLD, 10f));
        descriptionEmptyLabel.setFont(fontStyle.getFont(fontStyle.FontStyle.SEMIBOLD, 10f));
    }

    public void setFormTable(dataTable dataTable) {
        numberField.setText(dataTable.getNumber());
        capacityField.setText(dataTable.getCapacity());
        descriptionField.setText(dataTable.getDescription());

        tableIdToEdit = dataTable.getIdtable();
    }

    private void handleButton() {
        buttonBack.addActionListener(new java.awt.event.ActionListener() {
            @Override
            public void actionPerformed(java.awt.event.ActionEvent ae) {
                parentView.showDashboardTable();
            }
        });

        buttonReset.addActionListener(new java.awt.event.ActionListener() {
            @Override
            public void actionPerformed(java.awt.event.ActionEvent ae) {
                numberField.setText(null);
                capacityField.setText(null);
                descriptionField.setText(null);
            }
        });

        buttonSave.addActionListener(new java.awt.event.ActionListener() {
            @Override
            public void actionPerformed(java.awt.event.ActionEvent ae) {
                try {

                    String number = numberField.getText().trim();
                    String capacity = capacityField.getText().trim();
                    String description = descriptionField.getText().trim();

                    contentPanel.remove(numberEmptyLabel);
                    contentPanel.remove(capacityEmptyLabel);
                    contentPanel.remove(descriptionEmptyLabel);

                    String validation = authData.validateTableInput(number, capacity, description);

                    switch (validation) {
                        case "ALL_FIELDS_EMPTY":
                            contentPanel.add(numberEmptyLabel);
                            contentPanel.add(capacityEmptyLabel);
                            contentPanel.add(descriptionEmptyLabel);
                            break;
                        case "NUMBER_EMPTY":
                            contentPanel.add(numberEmptyLabel);
                            break;
                        case "CAPACITY_EMPTY":
                            contentPanel.add(capacityEmptyLabel);
                            break;
                        case "DESCRIPTION_EMPTY":
                            contentPanel.add(descriptionEmptyLabel);
                            break;
                        case "VALID":
                            boolean success = false;
                            if (tableIdToEdit == -1) {
                                success = authDataTable.insertDataTable(number, capacity, description);
                                if (success) {
                                    parentView.showDashboardTable();
                                    parentView.showSuccessPopUp("Data meja berhasil disimpan");
                                } else {
                                    parentView.showFailedPopUp("Data meja gagal disimpan");
                                }
                            } else {
                                success = authDataTable.updateDataTable(tableIdToEdit, number,
                                        capacity, description);
                                if (success) {
                                    parentView.showDashboardTable();
                                    parentView.showSuccessPopUp("Data meja berhasil diubah");
                                } else {
                                    parentView.showFailedPopUp("Data meja gagal diubah");
                                }
                            }
                            break;
                    }
                    contentPanel.revalidate();
                    contentPanel.repaint();
                } catch (Exception e) {
                    e.printStackTrace();
                }
            }
        });

    }
}
