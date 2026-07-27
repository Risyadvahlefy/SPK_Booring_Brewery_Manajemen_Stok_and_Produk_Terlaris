package com.main.views.dashboardAdmin.product;

import com.main.components.panelApps.contentPanel;
import com.main.models.entity.dataProduct;
import com.main.models.entity.listCompositionData;
import com.main.models.product.loadCompositionProduct;
import com.main.routes.dashboardAdminView;
import com.main.routes.mainFrame;
import com.main.services.authDataProduct;
import com.main.views.popUp.popUpConfrim;

import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.List;

import com.main.components.*;

public class productFormView extends contentPanel {

    private mainFrame parentApp;

    private dashboardAdminView parentView;

    private panelRounded contentPanel;

    private textLabel headerLabel, nameProductLabel, priceProductLabel, categoryProductLabel, imageProductLabel,
            descriptionProductLabel;

    private textLabel productEmptyLabel, priceEmptyLabel, categoryEmptyLabel, descriptionEmptyLabel;

    private textField nameProductField, priceProductField;
    private textField imagePathField;
    private textArea descriptionProductField;

    private buttonInputImage buttonInputImage;
    private textLabel pathImageLabel;

    private comboBox<String> categoryProductField;

    private buttonCustom buttonBack, buttonReset, buttonSave;

    private scrollPane scrollDescription;

    private authDataProduct authData = new authDataProduct();

    private int productIdToEdit = -1;

    private appIcons appIcons = new appIcons();
    private imageIcon backIcon = appIcons.getBackIconWhite(20, 20);
    private imageIcon resetIcon = appIcons.getDeleteIconWhite(20, 20);
    private imageIcon saveIcon = appIcons.getSaveIconWhite(20, 20);

    public productFormView(mainFrame parentApp, dashboardAdminView parentView) {
        super();
        this.parentApp = parentApp;
        this.parentView = parentView;
        initContent();
    }

    @Override
    public void initContent() {
        setPosition();
        setColor();
        setFont();
        handleButton();

        contentPanel.add(nameProductLabel);
        contentPanel.add(priceProductLabel);
        contentPanel.add(categoryProductLabel);
        contentPanel.add(descriptionProductLabel);
        contentPanel.add(imageProductLabel);

        contentPanel.add(nameProductField);
        contentPanel.add(priceProductField);
        contentPanel.add(categoryProductField);
        contentPanel.add(scrollDescription);

        contentPanel.add(buttonInputImage);
        contentPanel.add(imagePathField);
        contentPanel.add(pathImageLabel);

        contentPanel.add(buttonBack);
        contentPanel.add(buttonReset);
        contentPanel.add(buttonSave);

        add(headerLabel);
        add(contentPanel);

        setVisible(true);
    }

    private void setPosition() {
        contentPanel = new panelRounded(45, 80, 1210, 560, 10, 10);

        headerLabel = new textLabel("Input Data Produk", 45, 0, 400, 80);
        nameProductLabel = new textLabel("Nama produk", 55, 20, 300, 30);
        priceProductLabel = new textLabel("Harga produk", 55, 125, 300, 30);
        categoryProductLabel = new textLabel("Kategori produk", 630, 125, 300, 30);
        imageProductLabel = new textLabel("Gambar produk", 630, 20, 300, 30);
        descriptionProductLabel = new textLabel("Deskripsi produk", 55, 230, 300, 30);
        pathImageLabel = new textLabel("path : ", 630, 88, 525, 30);

        productEmptyLabel = new textLabel("Nama produk tidak boleh kosong!", 55, 88, 300, 25);
        priceEmptyLabel = new textLabel("Harga produk tidak boleh kosong!", 55, 193, 300, 25);
        categoryEmptyLabel = new textLabel("Kategori produk tidak boleh kosong!", 630, 193, 300, 25);
        descriptionEmptyLabel = new textLabel("Deskripsi produk tidak boleh kosong!", 55, 408, 400, 25);

        nameProductField = new textField(55, 55, 525, 10);
        priceProductField = new textField(55, 160, 525, 10);
        descriptionProductField = new textArea(55, 265, 1100, 140, 10);
        imagePathField = new textField(630, 55, 525, 10);

        nameProductField.setPlaceholder("Masukan nama produk");
        priceProductField.setPlaceholder("Masukan harga produk");
        descriptionProductField.setPlaceholder("Masukan deskripsi produk");

        buttonInputImage = new buttonInputImage("Masukan gambar produk", 630, 55, 525, 30, 10, imagePathField,
                pathImageLabel);

        String[] catergoryItems = { null, "Food", "Coffee", "Drink", "Snack" };
        categoryProductField = new comboBox<>(catergoryItems, 630, 160, 525, 30, 10);
        categoryProductField.setPlaceholder("Pilih kategori produk");

        buttonBack = new buttonCustom("    " + "Kembali", 55, 480, 140, 40, 10);
        buttonReset = new buttonCustom("    " + "Hapus", 855, 480, 140, 40, 10);
        buttonSave = new buttonCustom("    " + "Simpan", 1015, 480, 140, 40, 10);

        buttonBack.setIcon(backIcon);
        buttonReset.setIcon(resetIcon);
        buttonSave.setIcon(saveIcon);

        scrollDescription = new scrollPane(descriptionProductField, 55, 265, 1100, 140);
    }

    private void setColor() {
        headerLabel.setForeground(color.BLACK);
        contentPanel.setBackground(color.WHITE);

        scrollDescription.setBackground(color.WHITE);
        scrollDescription.getViewport().setOpaque(false);

        nameProductLabel.setForeground(color.BLACK);
        priceProductLabel.setForeground(color.BLACK);
        categoryProductLabel.setForeground(color.BLACK);
        descriptionProductLabel.setForeground(color.BLACK);
        pathImageLabel.setForeground(color.BLACK);

        productEmptyLabel.setForeground(color.RED);
        priceEmptyLabel.setForeground(color.RED);
        categoryEmptyLabel.setForeground(color.RED);
        descriptionEmptyLabel.setForeground(color.RED);
    }

    private void setFont() {
        headerLabel.setFont(fontStyle.getFont(fontStyle.FontStyle.BOLD, 30f));

        nameProductLabel.setFont(fontStyle.getFont(fontStyle.FontStyle.SEMIBOLD, 18f));
        priceProductLabel.setFont(fontStyle.getFont(fontStyle.FontStyle.SEMIBOLD, 18f));
        categoryProductLabel.setFont(fontStyle.getFont(fontStyle.FontStyle.SEMIBOLD, 18f));
        imageProductLabel.setFont(fontStyle.getFont(fontStyle.FontStyle.SEMIBOLD, 18f));
        descriptionProductLabel.setFont(fontStyle.getFont(fontStyle.FontStyle.SEMIBOLD, 18f));

        productEmptyLabel.setFont(fontStyle.getFont(fontStyle.FontStyle.SEMIBOLD, 10f));
        priceEmptyLabel.setFont(fontStyle.getFont(fontStyle.FontStyle.SEMIBOLD, 10f));
        categoryEmptyLabel.setFont(fontStyle.getFont(fontStyle.FontStyle.SEMIBOLD, 10f));
        descriptionEmptyLabel.setFont(fontStyle.getFont(fontStyle.FontStyle.SEMIBOLD, 10f));
        pathImageLabel.setFont(fontStyle.getFont(fontStyle.FontStyle.SEMIBOLD, 10f));
    }

    public void setFormProduct(dataProduct dataProduct) {
        nameProductField.setText(dataProduct.getNameProduct());
        String stringPrice = Integer.toString(dataProduct.getPrice());
        priceProductField.setText(stringPrice);
        categoryProductField.setSelectedItem(dataProduct.getCategory());
        descriptionProductField.setText(dataProduct.getDescription());

        byte[] imageBytes = dataProduct.getImageData();
        if (imageBytes != null && imageBytes.length > 0) {
            try {
                String fileExtension = (imageBytes[0] == (byte) 0xFF && imageBytes[1] == (byte) 0xD8) ? ".jpg" : ".png";
                File tempFile = File.createTempFile("product_image_", fileExtension);

                try (FileOutputStream fos = new FileOutputStream(tempFile)) {
                    fos.write(imageBytes);
                }

                String imageFilePath = tempFile.getAbsolutePath();
                imagePathField.setText(imageFilePath);
                pathImageLabel.setText("<html><body style='width:200px;'>Path : <br>" + imageFilePath);
            } catch (IOException e) {
                e.printStackTrace();
                imagePathField.setText("Error loading image");
                pathImageLabel.setText("Error loading image");
            }
        } else {
            imagePathField.setText("No image available");
            pathImageLabel.setText("No image available");
        }

        productIdToEdit = dataProduct.getIdProduct();
    }

    private void handleButton() {
        buttonBack.addActionListener(new java.awt.event.ActionListener() {
            @Override
            public void actionPerformed(java.awt.event.ActionEvent ae) {
                parentView.showDashboardProduct();
            }
        });

        buttonReset.addActionListener(new java.awt.event.ActionListener() {
            @Override
            public void actionPerformed(java.awt.event.ActionEvent ae) {
                nameProductField.setText(null);
                priceProductField.setText(null);
                categoryProductField.setSelectedItem(null);
                descriptionProductField.setText(null);
            }
        });

        buttonSave.addActionListener(new java.awt.event.ActionListener() {
            @Override
            public void actionPerformed(java.awt.event.ActionEvent ae) {
                try {
                    System.out.println("productIdToEdit = " + productIdToEdit);

                    String imageProduct = imagePathField.getText().trim();
                    String nameProduct = nameProductField.getText().trim();
                    String stringPrice = priceProductField.getText().trim();
                    String category = (String) categoryProductField.getSelectedItem();
                    String description = descriptionProductField.getText().trim();

                    contentPanel.remove(productEmptyLabel);
                    contentPanel.remove(priceEmptyLabel);
                    contentPanel.remove(categoryEmptyLabel);
                    contentPanel.remove(descriptionEmptyLabel);

                    String validation = authData.validateProductInput(imageProduct, nameProduct, category, stringPrice,
                            description);

                    switch (validation) {
                        case "ALL_FIELDS_EMPTY":
                            pathImageLabel.setText("Gambar produk tidak boleh kosong!");
                            pathImageLabel.setForeground(color.RED);
                            contentPanel.add(productEmptyLabel);
                            contentPanel.add(priceEmptyLabel);
                            contentPanel.add(categoryEmptyLabel);
                            contentPanel.add(descriptionEmptyLabel);
                            break;
                        case "IMAGE_PRODUCT_EMPTY":
                            pathImageLabel.setText("Gambar produk tidak boleh kosong!");
                            pathImageLabel.setForeground(color.RED);
                            break;
                        case "NAME_PRODUCT_EMPTY":
                            contentPanel.add(productEmptyLabel);
                            break;
                        case "PRICE_PRODUCT_EMPTY":
                            contentPanel.add(priceEmptyLabel);
                            break;
                        case "CATEGORY_PRODUCT_EMPTY":
                            contentPanel.add(categoryEmptyLabel);
                            break;
                        case "DESCRIPTION_PRODUCT_EMPTY":
                            contentPanel.add(descriptionEmptyLabel);
                            break;
                        case "VALID":
                            pathImageLabel.setForeground(color.BLACK);
                            int price = Integer.parseInt(stringPrice);
                            if (productIdToEdit == -1) {
                                parentView.showFormCompositionProduct(productIdToEdit, imageProduct, nameProduct, price,
                                        category, description, null);
                            } else {
                                popUpConfrim messagePopUp = parentView
                                        .showConfrimPopUp("Apakah ingin mengubah data komposisi produk?");

                                messagePopUp.getButtonConfrim().addActionListener(new java.awt.event.ActionListener() {
                                    @Override
                                    public void actionPerformed(java.awt.event.ActionEvent ae) {
                                        parentApp.hideGlassNotificationPanel();
                                        parentView.setCompositionModified(true);
                                        List<listCompositionData> currentComposition = loadCompositionProduct
                                                .getDataCompositonByProduct(productIdToEdit);

                                        parentView.showFormCompositionProduct(productIdToEdit, imageProduct,
                                                nameProduct, price, category,
                                                description, currentComposition);
                                        System.out.println("idProduct : " + productIdToEdit);
                                    }
                                });

                                messagePopUp.getButtonCancel().addActionListener(new java.awt.event.ActionListener() {
                                    @Override
                                    public void actionPerformed(java.awt.event.ActionEvent ae) {
                                        parentApp.hideGlassNotificationPanel();
                                        authDataProduct.updateDataProduct(productIdToEdit, imageProduct, nameProduct,
                                                price, category, description);
                                        productIdToEdit = -1;
                                        parentView.showSuccessPopUp("Data produk berhasil disimpan");
                                        parentView.showDashboardProduct();
                                    }
                                });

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
