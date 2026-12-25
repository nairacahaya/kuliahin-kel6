package com.kuliahin.kel6.model;

import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "laporan_konten")
public class LaporanKonten {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    @JoinColumn(name = "pelapor_id", nullable = false)
    private Pengguna pelapor;

    @Column(nullable = false)
    private Long kontenId;

    @Column(nullable = false)
    private String alasan;

    @Column(length = 1000)
    private String keterangan;

    @Column(nullable = false)
    private String status = "Baru";

    private LocalDateTime tanggalLaporan;

    private LocalDateTime tanggalDiproses;

    @ManyToOne
    @JoinColumn(name = "admin_id")
    private Admin adminPemroses;

    public LaporanKonten() {
    }

    public LaporanKonten(
            Pengguna pelapor,
            Long kontenId,
            String alasan,
            String keterangan) {

        this.pelapor = pelapor;
        this.kontenId = kontenId;
        this.alasan = alasan;
        this.keterangan = keterangan;
        this.status = "Baru";
        this.tanggalLaporan = LocalDateTime.now();
    }

    public Long getId() {
        return id;
    }

    public Pengguna getPelapor() {
        return pelapor;
    }

    public Long getKontenId() {
        return kontenId;
    }

    public String getAlasan() {
        return alasan;
    }

    public String getKeterangan() {
        return keterangan;
    }

    public String getStatus() {
        return status;
    }

    public LocalDateTime getTanggalLaporan() {
        return tanggalLaporan;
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

    public void setTanggalDiproses(LocalDateTime tanggalDiproses) {
        this.tanggalDiproses = tanggalDiproses;
    }

    public void setAdminPemroses(Admin adminPemroses) {
        this.adminPemroses = adminPemroses;
    }
}