package model;

public class Proyek {
    private int idProyek;
    private String namaProyek;
    private String lokasi;
    private String tanggalMulai;
    private String tanggalSelesai;
    private Divisi divisi;

    public int getIdProyek() { return idProyek; }
    public void setIdProyek(int idProyek) { this.idProyek = idProyek; }
    public String getNamaProyek() { return namaProyek; }
    public void setNamaProyek(String namaProyek) { this.namaProyek = namaProyek; }
    public String getLokasi() { return lokasi; }
    public void setLokasi(String lokasi) { this.lokasi = lokasi; }
    public String getTanggalMulai() { return tanggalMulai; }
    public void setTanggalMulai(String tanggalMulai) { this.tanggalMulai = tanggalMulai; }
    public String getTanggalSelesai() { return tanggalSelesai; }
    public void setTanggalSelesai(String tanggalSelesai) { this.tanggalSelesai = tanggalSelesai; }
    public Divisi getDivisi() { return divisi; }
    public void setDivisi(Divisi divisi) { this.divisi = divisi; }
}
