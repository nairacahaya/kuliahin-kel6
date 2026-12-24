package com.kuliahin.kel6.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;

public class UpdateProfilRequest {

    @NotBlank(message = "Nama tidak boleh kosong")
    private String nama;

    @NotBlank(message = "Email tidak boleh kosong")
    @Email(message = "Format email tidak valid")
    private String email;

    private String passwordLama;
    private String passwordBaru;

    public String getNama() { return nama; }
    public void setNama(String nama) { this.nama = nama; }

    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }

    public String getPasswordLama() { return passwordLama; }
    public void setPasswordLama(String passwordLama) { this.passwordLama = passwordLama; }

    public String getPasswordBaru() { return passwordBaru; }
    public void setPasswordBaru(String passwordBaru) { this.passwordBaru = passwordBaru; }
}
