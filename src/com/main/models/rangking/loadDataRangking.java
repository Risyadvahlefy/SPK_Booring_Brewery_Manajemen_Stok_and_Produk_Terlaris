package com.main.models.rangking;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.Statement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import javax.swing.table.DefaultTableModel;

import com.main.models.connectionDatabase;
import com.main.models.entity.dataRangking;

public class loadDataRangking {
    public static DefaultTableModel getAllDataRangkingByPeriode(String periode) {
        String[] dataHeader = {
                "ID", "ID", "Produk", "Score", "Rangking", "Periode", "Last Update", "Aksi"
        };

        DefaultTableModel tm = new DefaultTableModel(null, dataHeader);

        String query = "SELECT * FROM tbl_data_rangking WHERE periode = ? ORDER BY  `rank` ASC";
        try (Connection conn = connectionDatabase.getConnection();
                PreparedStatement state = conn.prepareStatement(query)) {

            state.setString(1, periode);
            ResultSet resultData = state.executeQuery();

            while (resultData.next()) {
                Object[] rowData = {
                        "RK00" + resultData.getInt("idRangking"),
                        resultData.getInt("idNormalisation"),
                        resultData.getString("product"),
                        String.format("%.3f", resultData.getDouble("score")),
                        resultData.getInt("rank"),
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

   public static dataRangking getDetailRangking(int idRangking) {
        dataRangking result = null;

        String query = "SELECT r.*, a.product, n.*, a.idAlternatif " +
                "FROM tbl_data_rangking r " +
                "JOIN tbl_data_normalisation n ON r.idNormalisation = n.idNormalisation " +
                "JOIN tbl_data_alternatif a ON n.idAlternatif = a.idAlternatif " +
                "WHERE r.idRangking = ?";

        try (Connection conn = connectionDatabase.getConnection();
            PreparedStatement ps = conn.prepareStatement(query)) {

            ps.setInt(1, idRangking);
            ResultSet rs = ps.executeQuery();

            if (rs.next()) {

                // 🔥 1. Ambil nilai normalisasi (K1 - K8)
                double[] nK = new double[8];
                for (int i = 0; i < 8; i++) {
                    nK[i] = rs.getDouble("K" + (i + 1));
                }

                // 🔥 2. Ambil bobot ternormalisasi
                List<Double> bobotList = getNormalizedBobot(conn);
                double[] bobotArray = new double[bobotList.size()];

                for (int i = 0; i < bobotList.size(); i++) {
                    bobotArray[i] = bobotList.get(i);
                }

                // 🔥 3. Hitung score ulang (opsional, biar validasi)
                double score = 0;
                for (int i = 0; i < bobotArray.length && i < nK.length; i++) {
                    score += bobotArray[i] * nK[i];
                }

                // 🔥 4. Buat rumus (string)
                StringBuilder rumus = new StringBuilder();

                for (int i = 0; i < bobotArray.length && i < nK.length; i++) {

                    if (i > 0) rumus.append(" + ");

                    rumus.append("(")
                            .append(String.format("%.4f", bobotArray[i]))
                            .append(" × ")
                            .append(String.format("%.3f", nK[i]))
                            .append(")");
                }

                rumus.append(" = ")
                    .append(String.format("%.3f", score));

                // 🔥 5. Set ke entity (VERSI BARU)
                result = new dataRangking(
                        rs.getInt("idRangking"),
                        rs.getInt("idAlternatif"),
                        rs.getString("product"),
                        score,
                        rs.getInt("rank"),
                        rs.getString("periode"),
                        rumus.toString(),
                        nK,            // 🔥 kirim normalisasi
                        bobotArray     // 🔥 kirim bobot
                );
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return result;
    }
    
    public static List<Double> getNormalizedBobot(Connection conn) {

        List<Double> list = new ArrayList<>();
        double total = 0;

        try (Statement st = conn.createStatement();
            ResultSet rs = st.executeQuery("SELECT weight FROM tbl_data_kriteria ORDER BY idKriteria ASC")) {

            while (rs.next()) {
                double w = rs.getDouble("weight");
                list.add(w);
                total += w;
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        List<Double> normalized = new ArrayList<>();
        for (double w : list) {
            normalized.add(w / total);
        }

        return normalized;
    }

    public static boolean isDataRankingExistForNormalisation(String periode, int idNormalisation) {
        String query = "SELECT COUNT(*) AS total FROM tbl_data_rangking WHERE periode = ? AND idNormalisation = ?";

        try (Connection conn = connectionDatabase.getConnection();
                PreparedStatement stmt = conn.prepareStatement(query)) {

            stmt.setString(1, periode);
            stmt.setInt(2, idNormalisation);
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
