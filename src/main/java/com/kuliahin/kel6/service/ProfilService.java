package com.kuliahin.kel6.service;

import com.kuliahin.kel6.dto.ProfilResponse;
import com.kuliahin.kel6.dto.UpdateProfilRequest;
import com.kuliahin.kel6.exception.BadRequestException;
import com.kuliahin.kel6.model.Pengguna;
import com.kuliahin.kel6.repository.PenggunaRepository;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
public class ProfilService {

    private final PenggunaRepository penggunaRepository;
    private final PasswordEncoder passwordEncoder;

    public ProfilService(PenggunaRepository penggunaRepository, PasswordEncoder passwordEncoder) {
        this.penggunaRepository = penggunaRepository;
        this.passwordEncoder = passwordEncoder;
    }

    // Melihat profil pengguna berdasarkan ID
    public ProfilResponse getProfil(int idPengguna) {
        Pengguna pengguna = penggunaRepository.findById(idPengguna)
                .orElseThrow(() -> new BadRequestException("Pengguna tidak ditemukan."));

        return new ProfilResponse(
                pengguna.getId(),
                pengguna.getNama(),
                pengguna.getEmail(),
                pengguna.getRole(),
                pengguna.getStatusAkun()
        );
    }

    // Mengubah nama, email, dan/atau password
    public ProfilResponse updateProfil(int idPengguna, UpdateProfilRequest request) {
        Pengguna pengguna = penggunaRepository.findById(idPengguna)
                .orElseThrow(() -> new BadRequestException("Pengguna tidak ditemukan."));

        // Cek jika email diubah dan ternyata sudah dipakai orang lain
        if (!pengguna.getEmail().equalsIgnoreCase(request.getEmail())
                && penggunaRepository.existsByEmail(request.getEmail())) {
            throw new BadRequestException("Email baru sudah digunakan oleh akun lain.");
        }

        pengguna.setNama(request.getNama());
        pengguna.setEmail(request.getEmail());

        // Jika pengguna ingin mengganti password
        if (request.getPasswordBaru() != null && !request.getPasswordBaru().isBlank()) {
            if (request.getPasswordLama() == null || request.getPasswordLama().isBlank()) {
                throw new BadRequestException("Password lama wajib diisi untuk mengganti password.");
            }
            if (!passwordEncoder.matches(request.getPasswordLama(), pengguna.getPassword())) {
                throw new BadRequestException("Password lama tidak sesuai.");
            }
            if (request.getPasswordBaru().length() < 6) {
                throw new BadRequestException("Password baru minimal 6 karakter.");
            }
            pengguna.setPassword(passwordEncoder.encode(request.getPasswordBaru()));
        }

        Pengguna updated = penggunaRepository.save(pengguna);

        return new ProfilResponse(
                updated.getId(),
                updated.getNama(),
                updated.getEmail(),
                updated.getRole(),
                updated.getStatusAkun()
        );
    }
}
