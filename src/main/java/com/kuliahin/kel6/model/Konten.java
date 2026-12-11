package com.kuliahin.kel6.model;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;

public abstract class Konten implements DapatDiulas {
    protected int idKonten;
    protected String judul;
    protected String deskripsi;
    protected String namaFile;
    protected String fileUrl;
    protected Date tanggalUpload;
    protected String status;
    protected List<Ulasan> daftarUlasan = new ArrayList<>();

    public Konten(String judul, String deskripsi, String namaFile, String fileUrl) {
        this.judul = judul;
        this.deskripsi = deskripsi;
        this.namaFile = namaFile;
        this.fileUrl = fileUrl;
        this.tanggalUpload = new Date();
        this.status = "TERSEDIA";
    }

    public abstract String getJenisKonten();

    @Override
    public void tambahUlasan(Ulasan ulasan) { daftarUlasan.add(ulasan); }

    @Override
    public double hitungRataRating() { return 0.0; }
}
