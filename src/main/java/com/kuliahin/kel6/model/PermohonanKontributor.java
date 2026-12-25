package com.kuliahin.kel6.model;

import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "permohonan_kontributor")
public class PermohonanKontributor {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    @JoinColumn(name = "mahasiswa_id", nullable = false)
    private Mahasiswa mahasiswa;

    @Column(nullable = false)
    private String status = "Menunggu";

    private String alasanPenolakan;

    private LocalDateTime tanggalPengajuan;

    private LocalDateTime tanggalDiproses;

    @ManyToOne
    @JoinColumn(name = "admin_id")
    private Admin adminPemroses;

    public PermohonanKontributor() {
    }

    public PermohonanKontributor(Mahasiswa mahasiswa) {
        this.mahasiswa = mahasiswa;
        this.status = "Menunggu";
        this.tanggalPengajuan = LocalDateTime.now();
    }

    public Long getId() {
        return id;
    }

    public Mahasiswa getMahasiswa() {
        return mahasiswa;
    }

    public String getStatus() {
        return status;
    }

    public String getAlasanPenolakan() {
        return alasanPenolakan;
    }

    public LocalDateTime getTanggalPengajuan() {
        return tanggalPengajuan;
    }

    public LocalDateTime getTanggalDiproses() {
        return tanggalDiproses;
    }

    public Admin getAdminPemroses() {
        return adminPemroses;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public void setAlasanPenolakan(String alasanPenolakan) {
        this.alasanPenolakan = alasanPenolakan;
    }

    public void setTanggalDiproses(LocalDateTime tanggalDiproses) {
        this.tanggalDiproses = tanggalDiproses;
    }

    public void setAdminPemroses(Admin adminPemroses) {
        this.adminPemroses = adminPemroses;
    }
}