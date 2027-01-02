package com.kuliahin.kel6.model;

import jakarta.persistence.Column;
import jakarta.persistence.DiscriminatorValue;
import jakarta.persistence.Entity;

@Entity
@DiscriminatorValue("MATERI_KULIAH")
public class MateriKuliah extends Konten {

    @Column(name = "mata_kuliah")
    private String mataKuliah;

    @Column(name = "jenis_materi")
    private String jenisMateri;

    @Column(name = "semester")
    private int semester;

    public MateriKuliah() {
        super();
    }

    public MateriKuliah(String judul, String deskripsi, String namaFile, String fileUrl,
                        String mataKuliah, String jenisMateri, int semester) {
        super(judul, deskripsi, namaFile, fileUrl);
        this.mataKuliah = mataKuliah;
        this.jenisMateri = jenisMateri;
        this.semester = semester;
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

    public String getJenisMateri() {
        return this.jenisMateri;
    }

    public void setJenisMateri(String jenisMateri) {
        this.jenisMateri = jenisMateri;
    }

    public int getSemester() {
        return this.semester;
    }

    public void setSemester(int semester) {
        this.semester = semester;
    }
}