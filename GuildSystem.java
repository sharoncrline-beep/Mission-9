import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

/**
 * ╔══════════════════════════════════════════════════════════╗
 *    Guild Mages Registration System
 *    Praktikum Java Collections Framework
 *    Menggunakan: Set | List | Map
 * ╚══════════════════════════════════════════════════════════╝
 */
public class GuildSystem {

    public static void main(String[] args) {

        System.out.println("==============================================");
        System.out.println("   GUILD MAGES - SISTEM PENDAFTARAN v2.0");
        System.out.println("==============================================\n");

        // ──────────────────────────────────────────────
        // [1] SET — Pencegah ID Dobel (KTP Anti-Duplikat)
        // ──────────────────────────────────────────────
        System.out.println("--- [SET] Registered Member IDs ---");

        Set<String> registeredID = new HashSet<>();

        registeredID.add("A01");           // ID pertama, diterima
        registeredID.add("A02");           // ID kedua, diterima
        registeredID.add("A01");           // DUPLIKAT! HashSet otomatis menolaknya

        // HashSet hanya menyimpan nilai unik,
        // sehingga "A01" yang kedua diabaikan tanpa error.
        System.out.println("Jumlah ID terdaftar: " + registeredID.size());
        // Output yang diharapkan: 2  (bukan 3, karena A01 dobel ditolak)
        System.out.println("Isi registeredID: " + registeredID);

        System.out.println();

        // ──────────────────────────────────────────────
        // [2] LIST — History Log Login (Berurutan & Boleh Dobel)
        // ──────────────────────────────────────────────
        System.out.println("--- [LIST] Login History Log ---");

        List<String> loginHistory = new ArrayList<>();

        loginHistory.add("A01 logged in");
        loginHistory.add("A02 logged in");

        // Iterasi menggunakan for-each loop
        for (String log : loginHistory) {
            System.out.println("  >> " + log);
        }

        System.out.println();

        // ──────────────────────────────────────────────
        // [3] MAP — Database Job Class (Pencarian Instan O(1))
        // ──────────────────────────────────────────────
        System.out.println("--- [MAP] Member Job Database ---");

        Map<String, String> memberJob = new HashMap<>();

        memberJob.put("A01", "Sniper");    // Key: ID, Value: Job
        memberJob.put("A02", "Healer");

        // .get() mengambil Value langsung berdasarkan Key (ID) tanpa perlu
        // loop — HashMap menghitung hash dari key "A02" lalu langsung
        // melompat ke lokasi data, sehingga pencarian berjalan O(1) / instan.
        String jobA02 = memberJob.get("A02");
        System.out.println("Job Class milik A02: " + jobA02);

        System.out.println();
        System.out.println("==============================================");
        System.out.println("   Sistem berhasil dijalankan tanpa error!");
        System.out.println("==============================================");
    }
}