package com.main.models.normalisation;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.Statement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

import javax.swing.table.DefaultTableModel;

import com.main.models.connectionDatabase;
import com.main.models.entity.dataNormalisation;

public class loadDataNormalisation {
        public static DefaultTableModel getAllDataNormalisationByPeriode(String periode) {
                String[] dataHeader = {
                                "ID", "ID", "Produk",
                                "K1", "K2", "K3", "K4", "K5", "K6", "K7", "K8",
                                "Periode", "Last Update", "Aksi"
                };

                DefaultTableModel tm = new DefaultTableModel(null, dataHeader);

                String query = "SELECT * FROM tbl_data_normalisation " +
                                "WHERE periode = ? ORDER BY idAlternatif ASC";
                try (Connection conn = connectionDatabase.getConnection();
                                PreparedStatement state = conn.prepareStatement(query)) {

                        state.setString(1, periode);
                        ResultSet resultData = state.executeQuery();

                        while (resultData.next()) {
                                Object[] rowData = {
                                                resultData.getInt("idNormalisation"),
                                                "DK00" + resultData.getInt("idAlternatif"),
                                                resultData.getString("product"),
                                                String.format("%.3f", resultData.getDouble("K1")),
                                                String.format("%.3f", resultData.getDouble("K2")),
                                                String.format("%.3f", resultData.getDouble("K3")),
                                                String.format("%.3f", resultData.getDouble("K4")),
                                                String.format("%.3f", resultData.getDouble("K5")),
                                                String.format("%.3f", resultData.getDouble("K6")),
                                                String.format("%.3f", resultData.getDouble("K7")),
                                                String.format("%.3f", resultData.getDouble("K8")),
                                                resultData.getString("periode"),
                                                resultData.getString("createAt")
                                };
                                tm.addRow(rowData);
                        }
                } catch (Exception e) {
                        e.printStackTrace();
                }
                return tm;
        }
        
        public static dataNormalisation getDetailNormalisation(int idNormalisation) {
                dataNormalisation data = null;

                try {
                        Connection conn = connectionDatabase.getConnection();

                        PreparedStatement ps = conn.prepareStatement(
                        "SELECT * FROM tbl_data_normalisation WHERE idNormalisation=?"
                        );
                        ps.setInt(1, idNormalisation);

                        ResultSet rs = ps.executeQuery();

                        if (rs.next()) {

                        int idAlternatif = rs.getInt("idAlternatif");

                        double[] val = new double[8];
                        double[] max = new double[8];
                        double[] min = new double[8];
                        String[] tipe = new String[8];

                        // 🔹 Ambil nilai asli
                        PreparedStatement psAlt = conn.prepareStatement(
                                "SELECT * FROM tbl_data_alternatif WHERE idAlternatif=?"
                        );
                        psAlt.setInt(1, idAlternatif);

                        ResultSet rsAlt = psAlt.executeQuery();

                        if (rsAlt.next()) {
                                for (int i = 0; i < 8; i++) {
                                val[i] = rsAlt.getDouble("K" + (i + 1));
                                }
                        }

                        // 🔹 Ambil tipe kriteria
                        ResultSet rsTipe = conn.prepareStatement(
                                "SELECT type FROM tbl_data_kriteria ORDER BY idKriteria ASC"
                        ).executeQuery();

                        int i = 0;
                        while (rsTipe.next()) {
                                tipe[i++] = rsTipe.getString("type");
                        }

                        // 🔹 Hitung max & min
                        Arrays.fill(min, Double.MAX_VALUE);

                        ResultSet rsAll = conn.prepareStatement(
                                "SELECT K1,K2,K3,K4,K5,K6,K7,K8 FROM tbl_data_alternatif"
                        ).executeQuery();

                        while (rsAll.next()) {
                                for (int j = 0; j < 8; j++) {
                                double v = rsAll.getDouble("K" + (j + 1));
                                max[j] = Math.max(max[j], v);
                                min[j] = Math.min(min[j], v);
                                }
                        }

                        // 🔥 Simpan ke object
                        data = new dataNormalisation(
                                rs.getInt("idNormalisation"),
                                idAlternatif,
                                rs.getString("product"),
                                val, max, min, tipe,
                                rs.getDouble("K1"),
                                rs.getDouble("K2"),
                                rs.getDouble("K3"),
                                rs.getDouble("K4"),
                                rs.getDouble("K5"),
                                rs.getDouble("K6"),
                                rs.getDouble("K7"),
                                rs.getDouble("K8")
                        );
                        }

                } catch (Exception e) {
                        e.printStackTrace();
                }

                return data;
        }

        public static boolean isDataNormalisationExistForAlternatif(String periode, int idAlternatif) {
                String query = "SELECT COUNT(*) AS total FROM tbl_data_normalisation WHERE periode = ? AND idAlternatif = ?";

                try (Connection conn = connectionDatabase.getConnection();
                                PreparedStatement stmt = conn.prepareStatement(query)) {

                        stmt.setString(1, periode);
                        stmt.setInt(2, idAlternatif);
                        ResultSet rs = stmt.executeQuery();

                        if (rs.next()) {
                                int count = rs.getInt("total");
                                return count > 0;
                        }

                } catch (SQLException e) {
                        e.printStackTrace();
                }

                return false;
        }

}
