package com.kuliahin.kel6.model;

public class KisiKisi extends Konten {
    private String mataKuliah;
    private String jenisUjian;
    private int jumlahTopik;

    public KisiKisi() {
        super();
    }
    
    public KisiKisi(String judul, String deskripsi, String namaFile, String fileUrl, String mataKuliah, String jenisUjian, int jumlahTopik) {
        super(judul, deskripsi, namaFile, fileUrl);
        this.mataKuliah = mataKuliah;
        this.jenisUjian = jenisUjian;
        this.jumlahTopik = jumlahTopik;
    }
    
    @Override
    public String getJenisKonten() {
        return "KISI_KISI";
    }

    public String getMataKuliah() {
        return this.mataKuliah;
    }

    public void setMataKuliah(String mataKuliah) {
        this.mataKuliah = mataKuliah;
    }

    public String getJenisUjian() {
        return this.jenisUjian;
    }

    public void setJenisUjian(String jenisUjian) {
        this.jenisUjian = jenisUjian;
    }

    public int getJumlahTopik() {
        return this.jumlahTopik;
    }

    public void setJumlahTopik(int jumlahTopik) {
        this.jumlahTopik = jumlahTopik;
    }
}