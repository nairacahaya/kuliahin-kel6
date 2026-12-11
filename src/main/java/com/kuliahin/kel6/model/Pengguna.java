package com.kuliahin.kel6.model;

public abstract class Pengguna {
    protected int id;
    protected String nama;
    protected String email;
    private String password;
    protected String statusAkun;

    public Pengguna(int id, String nama, String email, String password) {
        this.id = id;
        this.nama = nama;
        this.email = email;
        this.password = password;
        this.statusAkun = "AKTIF";
    }

    public abstract String getRole();
}