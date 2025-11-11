package model;

public class Kehadiran {
    private int idKehadiran;
    private Pegawai pegawai;
    private String tanggal;
    private String status;

    public int getIdKehadiran() { return idKehadiran; }
    public void setIdKehadiran(int idKehadiran) { this.idKehadiran = idKehadiran; }
    public Pegawai getPegawai() { return pegawai; }
    public void setPegawai(Pegawai pegawai) { this.pegawai = pegawai; }
    public String getTanggal() { return tanggal; }
    public void setTanggal(String tanggal) { this.tanggal = tanggal; }
    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }
}
