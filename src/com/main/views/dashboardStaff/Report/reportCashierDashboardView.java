package com.main.views.dashboardStaff.Report;

import com.main.components.*;
import com.main.components.panelApps.contentPanel;
import com.main.models.connectionDatabase;
import com.main.routes.dashboardStaffView;

import java.awt.BorderLayout;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.sql.Connection;
import java.util.HashMap;
import java.util.Map;

import net.sf.jasperreports.engine.*;
import net.sf.jasperreports.view.JRViewer;

public class reportCashierDashboardView extends contentPanel {
    
    private dashboardStaffView parentView;

    private textLabel headerLabel;
    private panelRounded headerPanel, contentPanel;
    private buttonCustom buttonPrint;

    // Menyimpan report Data Transaction
    private JasperPrint jasperPrint;

    private appIcons appIcons = new appIcons();
    private imageIcon printIcon = appIcons.getPrintIconWhite(20, 20);

    public reportCashierDashboardView(dashboardStaffView parentView) {
        super();
        this.parentView = parentView;
        initContent();
        initActions();
        // Langsung load report Data Transaction saat class diinisialisasi
        loadTransactionReport();
    }

    @Override
    public void initContent() {
        setPosition();
        setColor();
        setFont();

        headerPanel.add(buttonPrint);

        add(headerLabel);
        add(headerPanel);
        add(contentPanel);

        setVisible(true);
    }

    private void setPosition() {
        headerLabel = new textLabel("Data Transaction Report", 45, 0, 400, 80);
        headerPanel = new panelRounded(45, 80, 1210, 110, 10, 10);
        contentPanel = new panelRounded(45, 220, 1210, 410, 10, 10);
        contentPanel.setLayout(new BorderLayout()); // Penting untuk JRViewer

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
        // Event Button untuk print report
        buttonPrint.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                printReport();
            }
        });
    }

    private void loadTransactionReport() {
        try (Connection conn = connectionDatabase.getConnection()) {

            Map<String, Object> params = new HashMap<>();

            jasperPrint = loadJasperPrint("reportDataTransaction", params, conn);

            contentPanel.removeAll();
            contentPanel.add(new JRViewer(jasperPrint), BorderLayout.CENTER);
            contentPanel.revalidate();
            contentPanel.repaint();

        } catch (Exception ex) {
            ex.printStackTrace();
            parentView.showFailedPopUp("Gagal memuat report Data Transaction: " + ex.getMessage());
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

    private void printReport() {
        if (jasperPrint == null) {
            parentView.showFailedPopUp("Report belum dimuat. Silakan tunggu sebentar.");
            return;
        }

        try {
            java.awt.Window parentWindow = javax.swing.SwingUtilities.getWindowAncestor(this);
            java.awt.Frame parentFrame = (parentWindow instanceof java.awt.Frame) ? (java.awt.Frame) parentWindow : null;

            // Gunakan FileDialog bawaan OS
            java.awt.FileDialog fileDialog = new java.awt.FileDialog(parentFrame, "Simpan Laporan Data Transaction", java.awt.FileDialog.SAVE);
            
            // Default nama file
            fileDialog.setFile("Data_Transaction_Report.pdf");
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

            String successMsg = "<html><center>Laporan Data Transaction <b>" + fileToSave.getName() + "</b> berhasil disimpan!</center></html>";

            parentView.showSuccessPopUp(successMsg);

            // Opsional: buka foldernya
            try {
                java.awt.Desktop.getDesktop().open(new java.io.File(directory));
            } catch (Exception ex) {
                // Abaikan jika gagal
            }

        } catch (Exception e) {
            e.printStackTrace();
            parentView.showFailedPopUp("Gagal menyimpan laporan: " + e.getMessage());
        }
    }
}