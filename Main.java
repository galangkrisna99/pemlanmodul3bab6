package bab_6;

public class Main {
    public static void main(String[] args) {
        System.out.println("--- TESTCASE MANUSIA ---");
        System.out.println(new Manusia("Laki-laki Menikah", "111", true, true));
        System.out.println();
        System.out.println(new Manusia("Perempuan Menikah", "112", false, true));
        System.out.println();
        System.out.println(new Manusia("Belum Menikah", "113", true, false));

        System.out.println("\n--- TESTCASE MAHASISWA ---");
        System.out.println(new MahasiswaFILKOM("165150601111001", 2.8, "IPK < 3", "222", false, false));
        System.out.println();
        System.out.println(new MahasiswaFILKOM("235150701111002", 3.3, "IPK 3-3.5", "223", true, false));
        System.out.println();
        System.out.println(new MahasiswaFILKOM("205150201111003", 3.9, "IPK 3.5-4", "224", false, false));

        System.out.println("\n--- TESTCASE PEKERJA ---");
        System.out.println(new Pekerja(1000, 2024, 1, 1, 2, "Kerja 2 thn, anak 2", "331", true, true));
        System.out.println();
        System.out.println(new Pekerja(1000, 2017, 1, 1, 0, "Kerja 9 thn", "332", true, true));
        System.out.println();
        System.out.println(new Pekerja(1000, 2006, 1, 1, 10, "Kerja 20 thn, anak 10", "333", true, true));

        System.out.println("\n--- TESTCASE MANAGER ---");
        System.out.println(new Manager("HRD", 7500, 2011, 1, 1, 0, "Manager 15 thn", "441", true, true));
    }
}
