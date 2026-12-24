package com.kuliahin.kel6.model;

import jakarta.persistence.Column;
import jakarta.persistence.DiscriminatorValue;
import jakarta.persistence.Entity;
import java.time.LocalDate;

@Entity
@DiscriminatorValue("KONTRIBUTOR")
public class Kontributor extends Mahasiswa {

    @Column(name = "id_permohonan_kontributor")
    private Integer idPermohonanKontributor;

    @Column(name = "tanggal_disetujui")
    private LocalDate tanggalDisetujui;

    public Kontributor() {}

    public Kontributor(String nama, String email, String password, String nim, Integer idPermohonanKontributor) {
        super(nama, email, password, nim);
        this.idPermohonanKontributor = idPermohonanKontributor;
        this.tanggalDisetujui = LocalDate.now();
    }

    @Override
    public String getRole() {
        return "KONTRIBUTOR";
    }

    public Integer getIdPermohonanKontributor() {
        return idPermohonanKontributor;
    }

    public void setIdPermohonanKontributor(Integer idPermohonanKontributor) {
        this.idPermohonanKontributor = idPermohonanKontributor;
    }

    public LocalDate getTanggalDisetujui() {
        return tanggalDisetujui;
    }

    public void setTanggalDisetujui(LocalDate tanggalDisetujui) {
        this.tanggalDisetujui = tanggalDisetujui;
    }
}
