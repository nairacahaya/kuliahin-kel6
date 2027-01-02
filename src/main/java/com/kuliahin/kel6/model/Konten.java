package com.kuliahin.kel6.model;

import jakarta.persistence.Column;
import jakarta.persistence.DiscriminatorColumn;
import jakarta.persistence.DiscriminatorType;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Inheritance;
import jakarta.persistence.InheritanceType;
import jakarta.persistence.Table;
import jakarta.persistence.Temporal;
import jakarta.persistence.TemporalType;
import jakarta.persistence.Transient;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

@Entity
@Table(name = "konten")
@Inheritance(strategy = InheritanceType.SINGLE_TABLE)
@DiscriminatorColumn(name = "tipe_konten", discriminatorType = DiscriminatorType.STRING)
public abstract class Konten implements DapatDiulas {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_konten")
    protected int idKonten;

    @Column(name = "judul")
    protected String judul;

    @Column(name = "deskripsi")
    protected String deskripsi;

    @Column(name = "nama_file")
    protected String namaFile;

    @Column(name = "file_url")
    protected String fileUrl;

    @Temporal(TemporalType.TIMESTAMP)
    @Column(name = "tanggal_upload")
    protected Date tanggalUpload;

    @Column(name = "status")
    protected String status;

    @Transient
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
    public void tambahUlasan(Ulasan ulasan) {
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