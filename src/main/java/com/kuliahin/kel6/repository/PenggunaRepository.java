package com.kuliahin.kel6.repository;

import com.kuliahin.kel6.model.Pengguna;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.Optional;

public interface PenggunaRepository extends JpaRepository<Pengguna, Integer> {

    // Mencari pengguna berdasarkan email (untuk proses login)
    Optional<Pengguna> findByEmail(String email);

    // Mengecek apakah email sudah terdaftar (untuk validasi registrasi & ubah profil)
    boolean existsByEmail(String email);
}
