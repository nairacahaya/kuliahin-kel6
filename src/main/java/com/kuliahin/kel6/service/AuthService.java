package com.kuliahin.kel6.service;

import com.kuliahin.kel6.dto.LoginRequest;
import com.kuliahin.kel6.dto.ProfilResponse;
import com.kuliahin.kel6.dto.RegisterRequest;
import com.kuliahin.kel6.exception.BadRequestException;
import com.kuliahin.kel6.model.Mahasiswa;
import com.kuliahin.kel6.model.Pengguna;
import com.kuliahin.kel6.repository.PenggunaRepository;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
public class AuthService {

    private final PenggunaRepository penggunaRepository;
    private final PasswordEncoder passwordEncoder;

    public AuthService(PenggunaRepository penggunaRepository, PasswordEncoder passwordEncoder) {
        this.penggunaRepository = penggunaRepository;
        this.passwordEncoder = passwordEncoder;
    }

    // Registrasi Mahasiswa baru
    public ProfilResponse register(RegisterRequest request) {
        if (penggunaRepository.existsByEmail(request.getEmail())) {
            throw new BadRequestException("Email sudah terdaftar.");
        }

        // Hash password menggunakan BCrypt (FR-05)
        String hashedPassword = passwordEncoder.encode(request.getPassword());

        Mahasiswa mahasiswa = new Mahasiswa(
                request.getNama(),
                request.getEmail(),
                hashedPassword,
                request.getNim()
        );

        Pengguna saved = penggunaRepository.save(mahasiswa);

        return new ProfilResponse(
                saved.getId(),
                saved.getNama(),
                saved.getEmail(),
                saved.getRole(),
                saved.getStatusAkun()
        );
    }

    // Login (verifikasi email, password, dan status akun)
    public Pengguna login(LoginRequest request) {
        Pengguna pengguna = penggunaRepository.findByEmail(request.getEmail())
                .orElseThrow(() -> new BadRequestException("Email atau password salah."));

        if (!passwordEncoder.matches(request.getPassword(), pengguna.getPassword())) {
            throw new BadRequestException("Email atau password salah.");
        }

        if (!"aktif".equalsIgnoreCase(pengguna.getStatusAkun())) {
            throw new BadRequestException("Akun Anda sedang dinonaktifkan oleh Admin.");
        }

        return pengguna;
    }
}
