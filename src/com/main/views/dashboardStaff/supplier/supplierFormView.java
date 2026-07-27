package com.main.views.dashboardStaff.supplier;

import com.main.components.*;
import com.main.components.panelApps.contentPanel;
import com.main.models.entity.dataSupplier;
import com.main.routes.dashboardStaffView;
import com.main.services.authDataSupplier;
import com.main.auth.sessionLogin;

public class supplierFormView extends contentPanel {

    private dashboardStaffView parentView;

    private panelRounded contentPanel;

    private textLabel headerLabel;

    private textLabel nameLabel, quantityLabel, unitLabel, descriptionLabel;

    private textLabel nameEmptyLabel, quantityEmptyLabel, unitEmptyLabel, descriptionEmptyLabel;

    private textField nameField, quantityField;

    private comboBox<String> unitField;

    private textArea descriptionField;

    private buttonCustom buttonBack, buttonReset, buttonSave;

    private scrollPane scrollDescription;

    private authDataSupplier authData = new authDataSupplier();

    private int supplierIdToEdit = -1;

    int idStaff = sessionLogin.get().getIdStaff();

    private appIcons appIcons = new appIcons();
    private imageIcon backIcon = appIcons.getBackIconWhite(20, 20);
    private imageIcon resetIcon = appIcons.getDeleteIconWhite(20, 20);
    private imageIcon saveIcon = appIcons.getSaveIconWhite(20, 20);

    public supplierFormView(dashboardStaffView parentView) {
        super();
        this.parentView = parentView;
        initContent();
    }

    @Override
    public void initContent() {
        setLayout();
        setColor();
        setFont();
        handleButton();

        contentPanel.add(nameLabel);
        contentPanel.add(quantityLabel);
        contentPanel.add(unitLabel);
        contentPanel.add(descriptionLabel);

        contentPanel.add(nameField);
        contentPanel.add(quantityField);
        contentPanel.add(unitField);
        contentPanel.add(scrollDescription);

        contentPanel.add(buttonBack);
        contentPanel.add(buttonReset);
        contentPanel.add(buttonSave);

        add(headerLabel);
        add(contentPanel);

        setVisible(true);

    }

    private void setLayout() {
        headerLabel = new textLabel("Input Data Supplier", 45, 0, 400, 80);
        contentPanel = new panelRounded(45, 80, 1210, 560, 10, 10);

        nameLabel = new textLabel("Supplier", 55, 20, 300, 30);
        quantityLabel = new textLabel("Jumlah", 55, 125, 300, 30);
        unitLabel = new textLabel("Unit", 630, 125, 300, 30);
        descriptionLabel = new textLabel("Deskripsi", 55, 230, 300, 30);

        nameEmptyLabel = new textLabel("Nama supplier tidak boleh kosong!", 55, 88, 400, 25);
        quantityEmptyLabel = new textLabel("Jumlah tidak boleh kosong!", 55, 193, 300, 25);
        unitEmptyLabel = new textLabel("Unit tidak boleh kosong!", 630, 193, 300, 25);
        descriptionEmptyLabel = new textLabel("Deskripsi tidak boleh kosong!", 55, 408, 400, 25);

        nameField = new textField(55, 55, 1100, 10);
        quantityField = new textField(55, 160, 525, 10);

        String[] unitItems = { null, "Pcs", "Box", "Kg", "Liter", "Pack", "Dus", "Botol" };
        unitField = new comboBox<>(unitItems, 630, 160, 525, 30, 10);
        unitField.setPlaceholder("Pilih unit supplier");

        descriptionField = new textArea(55, 265, 1100, 140, 10);

        nameField.setPlaceholder("Masukan nama supplier");
        quantityField.setPlaceholder("Masukan jumlah supplier");
        descriptionField.setPlaceholder("Masukan deskripsi supplier");

        buttonBack = new buttonCustom("    " + "Kembali", 55, 480, 140, 40, 10);
        buttonReset = new buttonCustom("    " + "Hapus", 855, 480, 140, 40, 10);
        buttonSave = new buttonCustom("    " + "Simpan", 1015, 480, 140, 40, 10);

        buttonBack.setIcon(backIcon);
        buttonReset.setIcon(resetIcon);
        buttonSave.setIcon(saveIcon);

        scrollDescription = new scrollPane(descriptionField, 55, 265, 1100, 140);

    }

    private void setColor() {
        headerLabel.setForeground(color.BLACK);
        contentPanel.setBackground(color.WHITE);

        nameLabel.setForeground(color.BLACK);
        quantityLabel.setForeground(color.BLACK);
        unitLabel.setForeground(color.BLACK);
        descriptionLabel.setForeground(color.BLACK);

        nameEmptyLabel.setForeground(color.RED);
        quantityEmptyLabel.setForeground(color.RED);
        unitEmptyLabel.setForeground(color.RED);
        descriptionEmptyLabel.setForeground(color.RED);
    }

    private void setFont() {
        headerLabel.setFont(fontStyle.getFont(fontStyle.FontStyle.BOLD, 30f));

        nameLabel.setFont(fontStyle.getFont(fontStyle.FontStyle.SEMIBOLD, 18f));
        quantityLabel.setFont(fontStyle.getFont(fontStyle.FontStyle.SEMIBOLD, 18f));
        unitLabel.setFont(fontStyle.getFont(fontStyle.FontStyle.SEMIBOLD, 18f));
        descriptionLabel.setFont(fontStyle.getFont(fontStyle.FontStyle.SEMIBOLD, 18f));

        nameEmptyLabel.setFont(fontStyle.getFont(fontStyle.FontStyle.SEMIBOLD, 10f));
        quantityEmptyLabel.setFont(fontStyle.getFont(fontStyle.FontStyle.SEMIBOLD, 10f));
        unitEmptyLabel.setFont(fontStyle.getFont(fontStyle.FontStyle.SEMIBOLD, 10f));
        descriptionEmptyLabel.setFont(fontStyle.getFont(fontStyle.FontStyle.SEMIBOLD, 10f));
    }

    public void setFormSupplier(dataSupplier dataSupplier) {
        nameField.setText(dataSupplier.getNameSupplier());
        quantityField.setText(String.valueOf(dataSupplier.getQuantity()));
        unitField.setSelectedItem(dataSupplier.getUnit());
        descriptionField.setText(dataSupplier.getDescription());

        supplierIdToEdit = dataSupplier.getIdSupplier();
    }

    private void handleButton() {
        buttonBack.addActionListener(new java.awt.event.ActionListener() {
            @Override
            public void actionPerformed(java.awt.event.ActionEvent e) {
                parentView.showDashboardSupplier();
                System.err.println("idStaff : " + idStaff);
            }
        });

        buttonReset.addActionListener(new java.awt.event.ActionListener() {
            @Override
            public void actionPerformed(java.awt.event.ActionEvent e) {
                nameField.setText(null);
                quantityField.setText(null);
                unitField.setSelectedItem(null);
                descriptionField.setText(null);
            }
        });

        buttonSave.addActionListener(new java.awt.event.ActionListener() {
            @Override
            public void actionPerformed(java.awt.event.ActionEvent e) {
                try {
                    String nameSupplier = nameField.getText().trim();
                    String stringQuantity = quantityField.getText().trim();
                    String unit = (String) unitField.getSelectedItem();
                    String description = descriptionField.getText().trim();

                    // Bersihkan semua label error terlebih dahulu
                    contentPanel.remove(nameEmptyLabel);
                    contentPanel.remove(quantityEmptyLabel);
                    contentPanel.remove(unitEmptyLabel);
                    contentPanel.remove(descriptionEmptyLabel);

                    // Validasi input
                    String validation = authData.validateSupplierInput(nameSupplier, stringQuantity, unit, description);

                    switch (validation) {
                        case "ALL_FIELDS_EMPTY":
                            contentPanel.add(nameEmptyLabel);
                            contentPanel.add(quantityEmptyLabel);
                            contentPanel.add(unitEmptyLabel);
                            contentPanel.add(descriptionEmptyLabel);
                            break;

                        case "NAME_SUPPLIER_EMPTY":
                            contentPanel.add(nameEmptyLabel);
                            break;

                        case "QUANTITY_EMPTY":
                            contentPanel.add(quantityEmptyLabel);
                            break;

                        case "UNIT_EMPTY":
                            contentPanel.add(unitEmptyLabel);
                            break;

                        case "DESCRIPTION_EMPTY":
                            contentPanel.add(descriptionEmptyLabel);
                            break;

                        case "VALID":
                            boolean success = false;
                            double quantity = Double.parseDouble(stringQuantity);
                            if (supplierIdToEdit == -1) {
                                success = authDataSupplier.insertDataSupplier(idStaff, nameSupplier, quantity, unit,
                                        description);
                                if (success) {
                                    parentView.showDashboardSupplier();
                                    parentView.showSuccessPopUp("Data Supplier Successfully Saved");
                                } else {
                                    parentView.showFailedPopUp("Failed to Save Data Supplier");
                                }
                            } else {
                                success = authDataSupplier.updateDataSupplier(supplierIdToEdit, idStaff, nameSupplier,
                                        quantity,
                                        unit, description);
                                if (success) {
                                    parentView.showDashboardSupplier();
                                    parentView.showSuccessPopUp("Data Supplier Successfully Update");
                                } else {
                                    parentView.showFailedPopUp("Failed to Update Data Supplier");
                                }
                            }
                            break;
                    }

                    contentPanel.revalidate();
                    contentPanel.repaint();
                } catch (Exception ex) {
                    ex.printStackTrace();
                }
            }
        });
    }
}
