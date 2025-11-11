package model;

public class Pegawai {
    private int idPegawai;
    private String namaPegawai;
    private String jabatan;
    private Divisi divisi;

    public int getIdPegawai() { return idPegawai; }
    public void setIdPegawai(int idPegawai) { this.idPegawai = idPegawai; }
    public String getNamaPegawai() { return namaPegawai; }
    public void setNamaPegawai(String namaPegawai) { this.namaPegawai = namaPegawai; }
    public String getJabatan() { return jabatan; }
    public void setJabatan(String jabatan) { this.jabatan = jabatan; }
    public Divisi getDivisi() { return divisi; }
    public void setDivisi(Divisi divisi) { this.divisi = divisi; }

    @Override
    public String toString() { return namaPegawai; }
}
