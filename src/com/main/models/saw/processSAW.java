package com.main.models.saw;

import java.sql.*;
import java.util.*;

import com.main.models.connectionDatabase;
import com.main.models.rangking.insertDataRangking;
// Import class yang berisi method pengecekan
import com.main.models.rangking.loadDataRangking;
import com.main.models.rangking.updateDataRangking;
import com.main.models.normalisation.insertDataNormalisation;
import com.main.models.normalisation.loadDataNormalisation;
import com.main.models.normalisation.updateDataNormalisation;

public class processSAW {
    private static final int JUMLAH_KRITERIA = 8;

    public static void runSAW(String periode, List<Integer> idProductList) {
        try (Connection conn = connectionDatabase.getConnection()) {

            // STEP 1: Ambil data alternatif berdasarkan periode
            String queryAlternatif = "SELECT idAlternatif, product, K1, K2, K3, K4, K5, K6, K7, K8 "
                    + "FROM tbl_data_alternatif WHERE DATE(periode) = ?";
            PreparedStatement stmt = conn.prepareStatement(queryAlternatif);
            stmt.setString(1, periode);

            ResultSet rs = stmt.executeQuery();
            List<Map<String, Object>> alternatifList = new ArrayList<>();
            double[] max = new double[JUMLAH_KRITERIA];
            double[] min = new double[JUMLAH_KRITERIA];
            Arrays.fill(min, Double.MAX_VALUE);

            while (rs.next()) {
                Map<String, Object> alt = new HashMap<>();
                alt.put("idAlternatif", rs.getInt("idAlternatif"));
                alt.put("product", rs.getString("product"));
                for (int i = 0; i < JUMLAH_KRITERIA; i++) {
                    double value = rs.getDouble("K" + (i + 1));
                    alt.put("K" + (i + 1), value);
                    max[i] = Math.max(max[i], value);
                    min[i] = Math.min(min[i], value);
                }
                alternatifList.add(alt);
            }

            // Debug alternatif
            System.out.println("=== Data Alternatif ===");
            for (Map<String, Object> a : alternatifList) {
                System.out.println(a);
            }

            // STEP 2: Ambil data kriteria
            String queryKriteria = "SELECT * FROM tbl_data_kriteria ORDER BY idKriteria ASC";
            ResultSet rsKriteria = conn.createStatement().executeQuery(queryKriteria);

            List<Integer> rawBobotList = new ArrayList<>();
            List<Double> bobotList = new ArrayList<>(); // hasil normalisasi bobot
            List<String> tipeList = new ArrayList<>();

            double totalBobot = 0.0;

            while (rsKriteria.next()) {
                int rawBobot = rsKriteria.getInt("weight"); // bobot 1 sampai 5
                totalBobot += rawBobot;
                rawBobotList.add(rawBobot);
                tipeList.add(rsKriteria.getString("type").trim().toLowerCase());
            }

            // Normalisasi bobot ke nilai pecahan
            for (int raw : rawBobotList) {
                double normalised = raw / totalBobot;
                bobotList.add(normalised);
            }

            // Debug kriteria
            System.out.println("\n=== Bobot dan Tipe Kriteria ===");
            for (int i = 0; i < bobotList.size(); i++) {
                System.out.printf("K%d: %s, raw bobot = %d, bobot normalisasi = %.3f%n",
                        (i + 1), tipeList.get(i), rawBobotList.get(i), bobotList.get(i));
            }

            // STEP 3: Proses normalisasi dan hitung skor
            System.out.println("\n=== Perhitungan Normalisasi dan Skor SAW ===");
            for (Map<String, Object> alt : alternatifList) {
                double score = 0;
                System.out.println("\nProduk: " + alt.get("product"));

                for (int i = 0; i < JUMLAH_KRITERIA; i++) {
                    double nilai = (double) alt.get("K" + (i + 1));
                    double normalisasi = 0;
                    String tipe = (i < tipeList.size()) ? tipeList.get(i) : "benefit";

                    if (tipe.equals("benefit")) {
                        normalisasi = (max[i] == 0) ? 0 : nilai / max[i];
                    } else if (tipe.equals("cost")) {
                        normalisasi = (nilai == 0) ? 0 : min[i] / nilai;
                    }

                    double bobot = (i < bobotList.size()) ? bobotList.get(i) : 0;
                    double kontribusi = normalisasi * bobot;
                    score += kontribusi;

                    System.out.printf("K%d (%s): %.3f → norm: %.3f, bobot: %.4f, kontribusi: %.3f%n",
                            (i + 1), tipe, nilai, normalisasi, bobot, kontribusi);
                }

                alt.put("score", score);
                System.out.printf("Total Skor SAW: %.4f%n", score);
            }

            // STEP 4: Ranking
            System.out.println("\n=== Hasil Ranking ===");
            alternatifList.sort((a, b) -> Double.compare((double) b.get("score"), (double) a.get("score")));
            for (int i = 0; i < alternatifList.size(); i++) {
                Map<String, Object> alt = alternatifList.get(i);
                System.out.printf("RANK %d: %s (Skor: %.4f)%n", i + 1, alt.get("product"), alt.get("score"));
            }

            // === STEP 5 & 6: Simpan ke tbl_data_normalisation dan tbl_data_rangking ===
            for (int i = 0; i < alternatifList.size(); i++) {
                Map<String, Object> alt = alternatifList.get(i);

                int idAlternatif = (int) alt.get("idAlternatif");
                String product = (String) alt.get("product");
                double skor = (double) alt.get("score");
                int rank = i + 1;

                // Hitung normalisasi untuk masing-masing K1–K8
                double[] normK = new double[JUMLAH_KRITERIA];
                for (int j = 0; j < JUMLAH_KRITERIA; j++) {
                    double val = (double) alt.get("K" + (j + 1));
                    String tipe = (j < tipeList.size()) ? tipeList.get(j) : "benefit";

                    if (tipe.equals("benefit")) {
                        normK[j] = (max[j] == 0) ? 0 : val / max[j];
                    } else {
                        normK[j] = (val == 0) ? 0 : min[j] / val;
                    }
                }

                // === STEP 5: Simpan atau update data normalisasi ===
                if (loadDataNormalisation.isDataNormalisationExistForAlternatif(periode, idAlternatif)) {
                    updateDataNormalisation.updateNormalisation(
                            idAlternatif, product,
                            normK[0], normK[1], normK[2], normK[3],
                            normK[4], normK[5], normK[6], normK[7],
                            periode);
                } else {
                    insertDataNormalisation.insertNormalisation(
                            idAlternatif, product,
                            normK[0], normK[1], normK[2], normK[3],
                            normK[4], normK[5], normK[6], normK[7],
                            periode);
                }

                // Ambil idNormalisation untuk referensi ke tbl_data_rangking
                int idNormalisation = -1;
                String getIdQuery = "SELECT idNormalisation FROM tbl_data_normalisation WHERE periode = ? AND idAlternatif = ?";
                try (PreparedStatement stmtGetId = conn.prepareStatement(getIdQuery)) {
                    stmtGetId.setString(1, periode);
                    stmtGetId.setInt(2, idAlternatif);
                    ResultSet rsId = stmtGetId.executeQuery();
                    if (rsId.next()) {
                        idNormalisation = rsId.getInt("idNormalisation");
                    }
                }

                if (idNormalisation != -1) {
                    // === STEP 6: Simpan atau update data rangking ===
                    if (loadDataRangking.isDataRankingExistForNormalisation(periode, idNormalisation)) {
                        updateDataRangking.updateRangking(idNormalisation, product, skor, rank, periode);
                    } else {
                        insertDataRangking.insertRangking(idNormalisation, product, skor, rank, periode);
                    }
                }
            }

        } catch (Exception e) {
            System.err.println("Terjadi error: " + e.getMessage());
            e.printStackTrace();
        }
    }

    public static void recalculateSAWByKriteria(String periode) {
        try (Connection conn = connectionDatabase.getConnection()) {

            final int JUMLAH_KRITERIA = 8;

            // =========================
            // 1. Ambil data alternatif
            // =========================
            String queryAlternatif = "SELECT idAlternatif, product, K1, K2, K3, K4, K5, K6, K7, K8 " +
                    "FROM tbl_data_alternatif WHERE DATE(periode) = ?";

            PreparedStatement stmtAlt = conn.prepareStatement(queryAlternatif);
            stmtAlt.setString(1, periode);
            ResultSet rs = stmtAlt.executeQuery();

            List<Map<String, Object>> alternatifList = new ArrayList<>();
            double[] max = new double[JUMLAH_KRITERIA];
            double[] min = new double[JUMLAH_KRITERIA];
            Arrays.fill(min, Double.MAX_VALUE);

            while (rs.next()) {
                Map<String, Object> alt = new HashMap<>();
                alt.put("idAlternatif", rs.getInt("idAlternatif"));
                alt.put("product", rs.getString("product"));

                for (int i = 0; i < JUMLAH_KRITERIA; i++) {
                    double val = rs.getDouble("K" + (i + 1));
                    alt.put("K" + (i + 1), val);

                    max[i] = Math.max(max[i], val);
                    min[i] = Math.min(min[i], val);
                }

                alternatifList.add(alt);
            }

            // =========================
            // 2. Ambil data kriteria terbaru
            // =========================
            String queryKriteria = "SELECT * FROM tbl_data_kriteria ORDER BY idKriteria ASC";
            ResultSet rsKriteria = conn.createStatement().executeQuery(queryKriteria);

            List<Integer> rawBobotList = new ArrayList<>();
            List<Double> bobotList = new ArrayList<>();
            List<String> tipeList = new ArrayList<>();

            double totalBobot = 0;

            while (rsKriteria.next()) {
                int raw = rsKriteria.getInt("weight");
                totalBobot += raw;

                rawBobotList.add(raw);
                tipeList.add(rsKriteria.getString("type").trim().toLowerCase());
            }

            for (int raw : rawBobotList) {
                bobotList.add(raw / totalBobot);
            }

            // =========================
            // 3. Hitung ulang skor
            // =========================
            for (Map<String, Object> alt : alternatifList) {
                double score = 0;

                for (int i = 0; i < JUMLAH_KRITERIA; i++) {
                    double val = (double) alt.get("K" + (i + 1));
                    String tipe = tipeList.get(i);

                    double norm;

                    if (tipe.equals("benefit")) {
                        norm = (max[i] == 0) ? 0 : val / max[i];
                    } else {
                        norm = (val == 0) ? 0 : min[i] / val;
                    }

                    double kontribusi = norm * bobotList.get(i);
                    score += kontribusi;
                }

                alt.put("score", score);
            }

            // =========================
            // 4. Sorting ranking
            // =========================
            alternatifList.sort((a, b) ->
                    Double.compare((double) b.get("score"), (double) a.get("score"))
            );

            // =========================
            // 5. Update DB
            // =========================
            for (int i = 0; i < alternatifList.size(); i++) {
                Map<String, Object> alt = alternatifList.get(i);

                int idAlternatif = (int) alt.get("idAlternatif");
                String product = (String) alt.get("product");
                double score = (double) alt.get("score");
                int rank = i + 1;

                double[] normK = new double[JUMLAH_KRITERIA];

                for (int j = 0; j < JUMLAH_KRITERIA; j++) {
                    double val = (double) alt.get("K" + (j + 1));
                    String tipe = tipeList.get(j);

                    if (tipe.equals("benefit")) {
                        normK[j] = (max[j] == 0) ? 0 : val / max[j];
                    } else {
                        normK[j] = (val == 0) ? 0 : min[j] / val;
                    }
                }

                // === UPDATE NORMALISASI ===
                updateDataNormalisation.updateNormalisation(
                        idAlternatif, product,
                        normK[0], normK[1], normK[2], normK[3],
                        normK[4], normK[5], normK[6], normK[7],
                        periode
                );

                // ambil idNormalisation
                int idNormalisation = -1;
                String getId = "SELECT idNormalisation FROM tbl_data_normalisation WHERE periode = ? AND idAlternatif = ?";
                PreparedStatement stmtId = conn.prepareStatement(getId);
                stmtId.setString(1, periode);
                stmtId.setInt(2, idAlternatif);

                ResultSet rsId = stmtId.executeQuery();
                if (rsId.next()) {
                    idNormalisation = rsId.getInt("idNormalisation");
                }

                // === UPDATE RANKING ===
                if (idNormalisation != -1) {
                    updateDataRangking.updateRangking(
                            idNormalisation,
                            product,
                            score,
                            rank,
                            periode
                    );
                }
            }

            System.out.println("✅ Recalculate SAW berhasil setelah update kriteria!");

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
