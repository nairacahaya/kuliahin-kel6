package com.kuliahin.kel6.dto;

import com.kuliahin.kel6.model.LaporanKonten;
import java.time.LocalDateTime;

public class LaporanResponse {

    private Long id;
    private Long kontenId;
    private String namaPelapor;
    private String alasan;
    private String keterangan;
    private String status;
    private LocalDateTime tanggalLaporan;
    private LocalDateTime tanggalDiproses;
    private String namaAdmin;

    public LaporanResponse(LaporanKonten laporan) {
        this.id = laporan.getId();
        this.kontenId = laporan.getKontenId();
        this.namaPelapor = laporan.getPelapor().getNama();
        this.alasan = laporan.getAlasan();
        this.keterangan = laporan.getKeterangan();
        this.status = laporan.getStatus();
        this.tanggalLaporan = laporan.getTanggalLaporan();
        this.tanggalDiproses = laporan.getTanggalDiproses();

        if (laporan.getAdminPemroses() != null) {
            this.namaAdmin = laporan.getAdminPemroses().getNama();
        }
    }

    public Long getId() {
        return id;
    }

    public Long getKontenId() {
        return kontenId;
    }

    public String getNamaPelapor() {
        return namaPelapor;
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

    public String getNamaAdmin() {
        return namaAdmin;
    }
}