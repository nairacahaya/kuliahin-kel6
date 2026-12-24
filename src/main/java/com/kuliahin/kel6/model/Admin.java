package com.kuliahin.kel6.model;

import jakarta.persistence.DiscriminatorValue;
import jakarta.persistence.Entity;

@Entity
@DiscriminatorValue("ADMIN")
public class Admin extends Pengguna {

    public Admin() {}

    public Admin(String nama, String email, String password) {
        super(nama, email, password);
    }

    @Override
    public String getRole() {
        return "ADMIN";
    }
}
