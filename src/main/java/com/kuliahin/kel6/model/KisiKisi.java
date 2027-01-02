package com.kuliahin.kel6.model;

import jakarta.persistence.Column;
import jakarta.persistence.DiscriminatorValue;
import jakarta.persistence.Entity;

@Entity
@DiscriminatorValue("KISI_KISI")
public class KisiKisi extends Konten {

    @Column(name = "mata_kuliah")
    private String mataKuliah;

    @Column(name = "jenis_ujian")
    private String jenisUjian;

    @Column(name = "tahun_akademik")
    private String tahunAkademik;

    public KisiKisi() {
        super();
    }

    public KisiKisi(String judul, String deskripsi, String namaFile, String fileUrl,
                    String mataKuliah, String jenisUjian, String tahunAkademik) {
        super(judul, deskripsi, namaFile, fileUrl);
        this.mataKuliah = mataKuliah;
        this.jenisUjian = jenisUjian;
        this.tahunAkademik = tahunAkademik;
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

    public String getTahunAkademik() {
        return this.tahunAkademik;
    }

    public void setTahunAkademik(String tahunAkademik) {
        this.tahunAkademik = tahunAkademik;
    }
}