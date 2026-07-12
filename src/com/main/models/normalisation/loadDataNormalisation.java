package com.main.models.normalisation;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.Statement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import javax.swing.table.DefaultTableModel;

import com.main.models.connectionDatabase;

public class loadDataNormalisation {
        public static DefaultTableModel getAllDataNormalisationByPeriode(String periode) {
                String[] dataHeader = {
                                "ID", "ID", "Produk",
                                "K1", "K2", "K3", "K4", "K5", "K6", "K7", "K8",
                                "Periode", "Last Update"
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

        public static DefaultTableModel getAllDataNormalisationWithFormula(String periode) {

                String[] dataHeader = {
                                "ID", "ID", "Produk",
                                "K1", "K2", "K3", "K4", "K5", "K6", "K7", "K8",
                                "Periode", "Last Update"
                };

                DefaultTableModel tm = new DefaultTableModel(null, dataHeader);

                try (Connection conn = connectionDatabase.getConnection()) {

                        // 1. Ambil data alternatif (untuk nilai asli K1–K8)
                        String queryAlt = "SELECT idAlternatif, product, K1, K2, K3, K4, K5, K6, K7, K8 " +
                                        "FROM tbl_data_alternatif WHERE DATE(periode) = ?";
                        PreparedStatement stmtAlt = conn.prepareStatement(queryAlt);
                        stmtAlt.setString(1, periode);
                        ResultSet rsAlt = stmtAlt.executeQuery();

                        List<Map<String, Object>> alternatifList = new ArrayList<>();

                        double[] max = new double[8];
                        double[] min = new double[] {
                                        Double.MAX_VALUE, Double.MAX_VALUE, Double.MAX_VALUE, Double.MAX_VALUE,
                                        Double.MAX_VALUE, Double.MAX_VALUE, Double.MAX_VALUE, Double.MAX_VALUE
                        };

                        while (rsAlt.next()) {
                                Map<String, Object> alt = new HashMap<>();

                                int id = rsAlt.getInt("idAlternatif");
                                alt.put("idAlternatif", id);
                                alt.put("product", rsAlt.getString("product"));

                                for (int i = 0; i < 8; i++) {
                                        double val = rsAlt.getDouble("K" + (i + 1));
                                        alt.put("K" + (i + 1), val);

                                        max[i] = Math.max(max[i], val);
                                        min[i] = Math.min(min[i], val);
                                }

                                alternatifList.add(alt);
                        }

                        // 2. Ambil tipe kriteria
                        List<String> tipeList = new ArrayList<>();
                        try (Statement st = conn.createStatement();
                                        ResultSet rsKrit = st.executeQuery(
                                                        "SELECT type FROM tbl_data_kriteria ORDER BY idKriteria ASC")) {

                                while (rsKrit.next()) {
                                        tipeList.add(rsKrit.getString("type").trim().toLowerCase());
                                }
                        }

                        // 3. Ambil hasil normalisasi dari DB (hasil SAW resmi)
                        String queryNorm = "SELECT * FROM tbl_data_normalisation "
                                        + "WHERE periode = ? ORDER BY idAlternatif ASC";
                        PreparedStatement stmtNorm = conn.prepareStatement(queryNorm);
                        stmtNorm.setString(1, periode);
                        ResultSet rsNorm = stmtNorm.executeQuery();

                        Map<Integer, Map<String, Object>> normMap = new HashMap<>();

                        while (rsNorm.next()) {
                                Map<String, Object> norm = new HashMap<>();
                                for (int i = 1; i <= 8; i++) {
                                        norm.put("K" + i, rsNorm.getDouble("K" + i));
                                }
                                norm.put("createAt", rsNorm.getString("createAt"));
                                normMap.put(rsNorm.getInt("idAlternatif"), norm);
                        }

                        // 4. Gabungkan & tampilkan
                        for (Map<String, Object> alt : alternatifList) {

                                int idAlt = (int) alt.get("idAlternatif");
                                Map<String, Object> norm = normMap.get(idAlt);

                                if (norm == null)
                                        continue;

                                // Buat rumus untuk setiap kriteria
                                String[] rumus = new String[8];
                                for (int i = 0; i < 8; i++) {
                                        double val = (double) alt.get("K" + (i + 1));
                                        double normVal = (double) norm.get("K" + (i + 1));
                                        String tipe = (i < tipeList.size()) ? tipeList.get(i) : "benefit";

                                        rumus[i] = tipe.equals("benefit")
                                                        ? String.format("%.0f / %.0f = %.3f", val, max[i], normVal)
                                                        : String.format("%.0f / %.0f = %.3f", min[i], val, normVal);
                                }

                                Object[] rowData = {
                                                "DK00" + idAlt,
                                                idAlt,
                                                alt.get("product"),
                                                rumus[0], rumus[1], rumus[2], rumus[3],
                                                rumus[4], rumus[5], rumus[6], rumus[7],
                                                periode,
                                                norm.get("createAt")
                                };

                                tm.addRow(rowData);
                        }

                } catch (Exception e) {
                        e.printStackTrace();
                }

                return tm;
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
