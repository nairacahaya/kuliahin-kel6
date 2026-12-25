package com.kuliahin.kel6.model;

import jakarta.persistence.*;

@Entity
@Table(name = "pengguna")
@Inheritance(strategy = InheritanceType.SINGLE_TABLE)
@DiscriminatorColumn(name = "tipe_pengguna", discriminatorType = DiscriminatorType.STRING)
public abstract class Pengguna {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    protected int id;

    @Column(nullable = false)
    protected String nama;

    @Column(nullable = false, unique = true)
    protected String email;

    @Column(nullable = false)
    private String password;

    @Column(name = "role", nullable = false)
    protected String role = "MAHASISWA";

    @Column(name = "status_akun", nullable = false)
    protected String statusAkun = "aktif";

    public Pengguna() {}

    public Pengguna(String nama, String email, String password) {
        this.nama = nama;
        this.email = email;
        this.password = password;
        this.statusAkun = "aktif";
        this.role = "MAHASISWA";
    }

    // Abstract method yang wajib di-override oleh class turunan
    public String getRole() {
        return role;
    }

    // Getter dan Setter
    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getNama() {
        return nama;
    }

    public void setNama(String nama) {
        this.nama = nama;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public String getStatusAkun() {
        return statusAkun;
    }

    public void setStatusAkun(String statusAkun) {
        this.statusAkun = statusAkun;
    }
    public String getRoleAkses() {
    return role;
    }

    public void setRoleAkses(String role) {
        this.role = role;
    }
}
