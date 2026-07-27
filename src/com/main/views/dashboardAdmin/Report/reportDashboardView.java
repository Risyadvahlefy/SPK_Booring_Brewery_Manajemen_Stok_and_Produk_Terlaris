package com.main.views.dashboardAdmin.Report;

import com.main.components.*;
import com.main.components.panelApps.contentPanel;
import com.main.models.connectionDatabase;

import java.awt.BorderLayout;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.sql.Connection;
import java.util.HashMap;
import java.util.Map;

import javax.swing.JOptionPane;

import net.sf.jasperreports.engine.*;
import net.sf.jasperreports.view.JRViewer;

import com.main.routes.dashboardAdminView;

public class reportDashboardView extends contentPanel {

    private dashboardAdminView parentView;

    private textLabel headerLabel;
    private panelRounded headerPanel, contentPanel;
    private comboBox<String> reportField;
    private buttonCustom buttonPrint;

    private appIcons appIcons = new appIcons();
    private imageIcon printIcon = appIcons.getPrintIconWhite(20, 20);

    // Menyimpan report terakhir yang di-preview
    private JasperPrint jasperPrint;

    public reportDashboardView() {
        super();
        initContent();
        initActions();
    }

    public reportDashboardView(dashboardAdminView parentView) {
        super();
        this.parentView = parentView;
        initContent();
        initActions();
    }

    @Override
    public void initContent() {
        setPosition();
        setColor();
        setFont();

        headerPanel.add(buttonPrint);
        headerPanel.add(reportField);

        add(headerLabel);
        add(headerPanel);
        add(contentPanel);

        setVisible(true);
    }

    private void setPosition() {
        headerLabel = new textLabel("Data Report", 45, 0, 400, 80);
        headerPanel = new panelRounded(45, 80, 1210, 110, 10, 10);
        contentPanel = new panelRounded(45, 220, 1210, 410, 10, 10);
        contentPanel.setLayout(new BorderLayout()); // Penting untuk JRViewer

        String[] reportItems = {
                null,
                "Data Product",
                "Data Supplier",
                "Data Table",
                "Data Transaction",
                "Data Alternatif",
                "Data Kriteria",
                "Data Perangkingan",
                "Data Normalisasi"
        };

        reportField = new comboBox<>(reportItems, 40, 40, 300, 30, 10);
        reportField.setPlaceholder("Select Report");

        buttonPrint = new buttonCustom("     " + "Print", 1040, 35, 130, 40, 10);

        buttonPrint.setIcon(printIcon);
    }

    private void setColor() {
        headerLabel.setForeground(color.BLACK);
        headerPanel.setBackground(color.WHITE);
        contentPanel.setBackground(color.WHITE);
    }

    private void setFont() {
        headerLabel.setFont(fontStyle.getFont(fontStyle.FontStyle.BOLD, 30f));
    }

    private void initActions() {
        // Event ComboBox untuk preview report
        reportField.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                String selectedReport = (String) reportField.getSelectedItem();
                if (selectedReport != null) {
                    previewReport(selectedReport);
                }
            }
        });

        // Event Button untuk print report
        buttonPrint.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                printReport();
            }
        });
    }

    private void previewReport(String reportName) {
        try (Connection conn = connectionDatabase.getConnection()) {

            String baseFileName = getReportBaseName(reportName);

            if (baseFileName == null) {
                showFailedMessage("Report belum tersedia untuk pilihan ini.");
                return;
            }

            Map<String, Object> params = new HashMap<>();
            // params.put("parameterName", value);

            jasperPrint = loadJasperPrint(baseFileName, params, conn);

            contentPanel.removeAll();
            contentPanel.add(new JRViewer(jasperPrint), BorderLayout.CENTER);
            contentPanel.revalidate();
            contentPanel.repaint();

        } catch (Exception ex) {
            ex.printStackTrace();
            showFailedMessage("Gagal memuat report: " + ex.getMessage());
        }
    }

    private void printReport() {
        if (jasperPrint == null) {
            showFailedMessage("Silakan preview report terlebih dahulu.");
            return;
        }

        try {
            java.awt.Window parentWindow = javax.swing.SwingUtilities.getWindowAncestor(this);
            java.awt.Frame parentFrame = (parentWindow instanceof java.awt.Frame) ? (java.awt.Frame) parentWindow : null;

            // Gunakan FileDialog bawaan OS (lebih native dibanding JFileChooser)
            java.awt.FileDialog fileDialog = new java.awt.FileDialog(parentFrame, "Simpan Laporan",
                    java.awt.FileDialog.SAVE);

            String selectedReport = (String) reportField.getSelectedItem();
            if (selectedReport == null)
                selectedReport = "Laporan";

            // Default nama file
            fileDialog.setFile(selectedReport.replace(" ", "_") + ".pdf");
            fileDialog.setLocationRelativeTo(parentWindow != null ? parentWindow : null);

            fileDialog.setVisible(true);

            // Ambil lokasi yang dipilih user
            String directory = fileDialog.getDirectory();
            String filename = fileDialog.getFile();

            if (directory == null || filename == null) {
                // User menekan Cancel
                return;
            }

            java.io.File fileToSave = new java.io.File(directory, filename);

            // Ekspor ke PDF
            JasperExportManager.exportReportToPdfFile(jasperPrint, fileToSave.getAbsolutePath());

            String successMsg = "<html><center>Laporan <b>" + fileToSave.getName() + "</b> berhasil disimpan!</center></html>";

            showSuccessMessage(successMsg);

            // Opsional: buka foldernya
            try {
                java.awt.Desktop.getDesktop().open(new java.io.File(directory));
            } catch (Exception ex) {
                // Abaikan jika gagal
            }

        } catch (Exception e) {
            e.printStackTrace();
            showFailedMessage("Gagal menyimpan laporan: " + e.getMessage());
        }
    }

    private void showSuccessMessage(String message) {
        if (parentView != null) {
            parentView.showSuccessPopUp(message);
        } else {
            JOptionPane.showMessageDialog(this, message);
        }
    }

    private void showFailedMessage(String message) {
        if (parentView != null) {
            parentView.showFailedPopUp(message);
        } else {
            JOptionPane.showMessageDialog(this, message);
        }
    }

    private JasperPrint loadJasperPrint(String baseFileName, Map<String, Object> params, Connection conn) throws Exception {
        String jasperPath = "/com/main/report/" + baseFileName + ".jasper";
        String jrxmlPath = "/com/main/report/" + baseFileName + ".jrxml";

        java.io.InputStream jasperStream = getClass().getResourceAsStream(jasperPath);
        if (jasperStream != null) {
            try {
                return JasperFillManager.fillReport(jasperStream, params, conn);
            } catch (Throwable t) {
                System.err.println("Warning: .jasper loading failed (" + t.getMessage() + "). Falling back to .jrxml compilation.");
            }
        }

        java.io.InputStream jrxmlStream = getClass().getResourceAsStream(jrxmlPath);
        if (jrxmlStream != null) {
            JasperReport jasperReport = JasperCompileManager.compileReport(jrxmlStream);
            return JasperFillManager.fillReport(jasperReport, params, conn);
        }

        throw new JRException("File report " + baseFileName + " tidak ditemukan.");
    }

    private String getReportBaseName(String reportName) {
        if ("Data Product".equals(reportName)) {
            return "reportDataProduct";
        } else if ("Data Supplier".equals(reportName)) {
            return "reportDataSupplier";
        } else if ("Data Table".equals(reportName)) {
            return "reportDataTable";
        } else if ("Data Transaction".equals(reportName)) {
            return "reportDataTransaction";
        } else if ("Data Alternatif".equals(reportName)) {
            return "reportDataAlternatif";
        } else if ("Data Kriteria".equals(reportName)) {
            return "reportDataKriteria";
        } else if ("Data Perangkingan".equals(reportName)) {
            return "reportDataPerangking";
        } else if ("Data Normalisasi".equals(reportName)) {
            return "reportDataNormalisation";
        }
        return null;
    }
}
