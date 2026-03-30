package bab_6;
// Gede Galang Krisna Sumarcana-255150700111026-TIA
public class Manusia {
    private String nama;
    private boolean jenisKelamin;
    private String nik;
    private boolean menikah;

    public Manusia(String nama, String nik, boolean jenisKelamin, boolean menikah) {
        this.nama = nama;
        this.nik = nik;
        this.jenisKelamin = jenisKelamin;
        this.menikah = menikah;
}
    public void setNama(String nama) { this.nama = nama; }
    public String getNama() { return nama; }
    public void setNik(String nik) { this.nik = nik; }
    public String getNik() { return nik; }
    public void setJenisKelamin(boolean jenisKelamin) { this.jenisKelamin = jenisKelamin; }
    public boolean getJenisKelamin() { return jenisKelamin; }
    public void setMenikah(boolean menikah) { this.menikah = menikah; }
    public boolean isMenikah() { return menikah; }

    public double getTunjangan() {
        if (menikah) {
            return jenisKelamin ? 25.0 : 20.0;
        } else {
            return 15.0;
        }
    }

    public double getPendapatan() {
        return getTunjangan();
    }

    @Override
    public String toString() {
        String jk = jenisKelamin ? "Laki-laki" : "Perempuan";
        return String.format("nama\t\t: %s\nnik\t\t: %s\njenisKelamin\t: %s\npendapatan\t: %.1f", 
                nama, nik, jk, getPendapatan());
    }
}

