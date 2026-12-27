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

    public Konten() {
        this.daftarUlasan = new ArrayList<>();
        this.tanggalUpload = new Date();
        this.status = "TERSEDIA";
    }
    
    public Konten(String judul, String deskripsi, String namaFile, String fileUrl) {
        this.judul = judul;
        this.deskripsi = deskripsi;
        this.namaFile = namaFile;
        this.fileUrl = fileUrl;
        this.tanggalUpload = new Date();
        this.status = "TERSEDIA";
        this.daftarUlasan = new ArrayList<>();
    }

    public abstract String getJenisKonten();

    @Override
    public void tambahUlasan(Ulasan ulasan){
        if (ulasan != null) {
            this.daftarUlasan.add(ulasan);
        }
    }

    @Override
    public double hitungRataRating() {
        if (this.daftarUlasan == null || this.daftarUlasan.isEmpty()) {
            return 0.0;
        }
        
        int total = 0;
        for (int i = 0; i < this.daftarUlasan.size(); i++) {
            total += this.daftarUlasan.get(i).getRating();
        }
        return (double) total / this.daftarUlasan.size();
    }
    
    public int getIdKonten() {
        return this.idKonten;
    }

    public void setIdKonten(int idKonten) {
        this.idKonten = idKonten;
    }

    public String getJudul() {
        return this.judul;
    }

    public void setJudul(String judul) {
        this.judul = judul;
    }

    public String getDeskripsi() {
        return this.deskripsi;
    }

    public void setDeskripsi(String deskripsi) {
        this.deskripsi = deskripsi;
    }

    public String getNamaFile() {
        return this.namaFile;
    }

    public void setNamaFile(String namaFile) {
        this.namaFile = namaFile;
    }

    public String getFileUrl() {
        return this.fileUrl;
    }

    public void setFileUrl(String fileUrl) {
        this.fileUrl = fileUrl;
    }

    public Date getTanggalUpload() {
        return this.tanggalUpload;
    }

    public void setTanggalUpload(Date tanggalUpload) {
        this.tanggalUpload = tanggalUpload;
    }

    public String getStatus() {
        return this.status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public List<Ulasan> getDaftarUlasan() {
        return this.daftarUlasan;
    }

    public void setDaftarUlasan(List<Ulasan> daftarUlasan) {
        this.daftarUlasan = daftarUlasan;
    }
}
