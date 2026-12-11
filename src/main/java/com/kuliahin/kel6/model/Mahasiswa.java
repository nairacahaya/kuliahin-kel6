package com.kuliahin.kel6.model;

public class Mahasiswa extends Pengguna {
    private String nim;

    public Mahasiswa(int id, String nama, String email, String password, String nim) {
        super(id, nama, email, password);
        this.nim = nim;
    }

    @Override
    public String getRole() {
        return "MAHASISWA";
    }
}
