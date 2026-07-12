package com.main.views.dashboardStaff;

import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;

import javax.swing.JLabel;

import com.main.components.panelApps.contentPanel;
import com.main.components.panelApps.headerPanel;
import com.main.controller.searchableView;
import com.main.auth.sessionManager;
import com.main.components.*;

public class headerDashboardView extends headerPanel {

    private parentDashboardStaff parentDashboard;

    private panelRounded brandPanel;

    private textLabel welcomeLabel;
    private appIcons appIcons = new appIcons();
    private imageIcon brandLogo = appIcons.getCoffeAppIcon(50, 50);

    private textField searchField;

    private String nameStaff;

    public headerDashboardView(parentDashboardStaff parentDashboard) {
        super();
        this.parentDashboard = parentDashboard;

        if (sessionManager.getStaffData() != null) {
            nameStaff = sessionManager.getStaffData().getName();
        } else {
            nameStaff = "User";
            System.err.println("⚠️ sessionManager.getStaffData() null saat inisialisasi headerDashboardView");
        }
        initContent();
    }

    private void initContent() {
        setPosition();
        setColor();
        setFont();

        brandPanel.add(brandLogo);

        add(brandPanel);
        add(searchField);
        add(welcomeLabel);

        setVisible(true);
    }

    private void setPosition() {
        brandPanel = new panelRounded(0, 0, 80, 80, 0, 0);
        welcomeLabel = new textLabel("Selamat Datang" + " ,  " + nameStaff, 140, 0, 400, 80);
        brandLogo.setBounds(15, 15, 50, 50);

        searchField = new textField(640, 25, 400, 10);
        searchField.setPlaceholder("Search");

        searchField.addKeyListener(new KeyAdapter() {
            @Override
            public void keyReleased(KeyEvent e) {
                String keyword = searchField.getText();

                contentPanel current = parentDashboard.getCurrentContent();
                if (current instanceof searchableView) {
                    ((searchableView) current).filterDataByKeyword(keyword);
                }
            }
        });

    }

    private void setColor() {
        setBackground(color.WHITE);
        brandPanel.setBackground(color.DARKGREEN);
        welcomeLabel.setForeground(color.DARKGREEN);

    }

    private void setFont() {
        welcomeLabel.setFont(fontStyle.getFont(fontStyle.FontStyle.SEMIBOLD, 20f));
    }

    public textField getSearchField() {
        return searchField;
    }

}