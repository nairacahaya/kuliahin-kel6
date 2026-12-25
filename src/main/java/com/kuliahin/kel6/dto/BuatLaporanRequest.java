package com.kuliahin.kel6.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.Size;

public class BuatLaporanRequest {

    @NotNull(message = "ID konten wajib diisi")
    @Positive(message = "ID konten harus lebih dari 0")
    private Long kontenId;

    @NotBlank(message = "Alasan laporan wajib diisi")
    private String alasan;

    @Size(max = 1000, message = "Keterangan maksimal 1000 karakter")
    private String keterangan;

    public Long getKontenId() {
        return kontenId;
    }

    public void setKontenId(Long kontenId) {
        this.kontenId = kontenId;
    }

    public String getAlasan() {
        return alasan;
    }

    public void setAlasan(String alasan) {
        this.alasan = alasan;
    }

    public String getKeterangan() {
        return keterangan;
    }

    public void setKeterangan(String keterangan) {
        this.keterangan = keterangan;
    }
}