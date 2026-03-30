package bab_6;
import java.time.LocalDate;

public class Pekerja extends Manusia {
    protected double gaji;
    private LocalDate tahunMasuk;
    private int jumlahAnak;

    public Pekerja(double gaji, int tahun, int bulan, int hari, int jumlahAnak, String nama, String nik, boolean jenisKelamin, boolean menikah) {
        super(nama, nik, jenisKelamin, menikah);
        this.gaji = gaji;
        this.tahunMasuk = LocalDate.of(tahun, bulan, hari);
        this.jumlahAnak = jumlahAnak;
    }

    public double getBonus() {
        int lamaBekerja = LocalDate.now().getYear() - tahunMasuk.getYear();
        if (lamaBekerja <= 5) return 0.05 * gaji;
        if (lamaBekerja <= 10) return 0.10 * gaji;
        return 0.15 * gaji;
    }

    @Override
    public double getPendapatan() {
        return super.getPendapatan() + gaji + getBonus() + (jumlahAnak * 20.0);
    }

    @Override
    public String toString() {
        return super.toString() + String.format("\ntahun masuk\t: %d %d %d\njumlah anak\t: %d\ngaji\t\t: %.1f", 
                tahunMasuk.getDayOfMonth(), tahunMasuk.getMonthValue(), tahunMasuk.getYear(), jumlahAnak, gaji);
    }  
}
