package com.kuliahin.kel6.model;

import jakarta.persistence.DiscriminatorValue;
import jakarta.persistence.Entity;

@Entity
@DiscriminatorValue("MAHASISWA")
public class Mahasiswa extends Pengguna {

    private String nim;

    public Mahasiswa() {}

    public Mahasiswa(String nama, String email, String password, String nim) {
        super(nama, email, password);
        this.nim = nim;
    }

    @Override
    public String getRole() {
        return "MAHASISWA";
    }

    public String getNim() {
        return nim;
    }

    public void setNim(String nim) {
        this.nim = nim;
    }
}
