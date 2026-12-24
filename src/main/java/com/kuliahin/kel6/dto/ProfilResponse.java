package com.kuliahin.kel6.dto;

public class ProfilResponse {

    private int id;
    private String nama;
    private String email;
    private String role;
    private String statusAkun;

    public ProfilResponse(int id, String nama, String email, String role, String statusAkun) {
        this.id = id;
        this.nama = nama;
        this.email = email;
        this.role = role;
        this.statusAkun = statusAkun;
    }

    public int getId() { return id; }
    public String getNama() { return nama; }
    public String getEmail() { return email; }
    public String getRole() { return role; }
    public String getStatusAkun() { return statusAkun; }
}
