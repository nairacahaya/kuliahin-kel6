package com.kuliahin.kel6.model;

public class MateriKuliah extends Konten {

    private String mataKuliah;
    private int pertemuanKe;
    private String dosenPengampu;

    public MateriKuliah() {
        super();
    }

    public MateriKuliah(String judul, String deskripsi, String namaFile, String fileUrl, String mataKuliah, int pertemuanKe, String dosenPengampu) {
        super(judul, deskripsi, namaFile, fileUrl);
        this.mataKuliah = mataKuliah;
        this.pertemuanKe = pertemuanKe;
        this.dosenPengampu = dosenPengampu;
    }

    @Override
    public String getJenisKonten() {
        return "MATERI_KULIAH";
    }

    public String getMataKuliah() {
        return this.mataKuliah;
    }

    public void setMataKuliah(String mataKuliah) {
        this.mataKuliah = mataKuliah;
    }

    public int getPertemuanKe() {
        return this.pertemuanKe;
    }

    public void setPertemuanKe(int pertemuanKe) {
        this.pertemuanKe = pertemuanKe;
    }

    public String getDosenPengampu() {
        return this.dosenPengampu;
    }

    public void setDosenPengampu(String dosenPengampu) {
        this.dosenPengampu = dosenPengampu;
    }
}