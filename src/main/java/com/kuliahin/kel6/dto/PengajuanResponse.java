package com.kuliahin.kel6.dto;

import java.time.LocalDateTime;

public class PengajuanResponse {

    private Long id;
    private String namaPemohon;
    private String emailPemohon;
    private String nim;
    private String status;
    private String alasanPenolakan;
    private LocalDateTime tanggalPengajuan;
    private LocalDateTime tanggalDiproses;

    public PengajuanResponse(
            Long id,
            String namaPemohon,
            String emailPemohon,
            String nim,
            String status,
            String alasanPenolakan,
            LocalDateTime tanggalPengajuan,
            LocalDateTime tanggalDiproses) {

        this.id = id;
        this.namaPemohon = namaPemohon;
        this.emailPemohon = emailPemohon;
        this.nim = nim;
        this.status = status;
        this.alasanPenolakan = alasanPenolakan;
        this.tanggalPengajuan = tanggalPengajuan;
        this.tanggalDiproses = tanggalDiproses;
    }

    public Long getId() {
        return id;
    }

    public String getNamaPemohon() {
        return namaPemohon;
    }

    public String getEmailPemohon() {
        return emailPemohon;
    }

    public String getNim() {
        return nim;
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
}