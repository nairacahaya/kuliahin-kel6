package com.kuliahin.kel6.service;

import com.kuliahin.kel6.model.LaporanKonten;
import com.kuliahin.kel6.model.Pengguna;
import com.kuliahin.kel6.repository.LaporanKontenRepository;
import com.kuliahin.kel6.repository.PenggunaRepository;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class LaporanKontenService {

    private final LaporanKontenRepository laporanRepository;
    private final PenggunaRepository penggunaRepository;

    public LaporanKontenService(
            LaporanKontenRepository laporanRepository,
            PenggunaRepository penggunaRepository) {

        this.laporanRepository = laporanRepository;
        this.penggunaRepository = penggunaRepository;
    }

    @Transactional
    public LaporanKonten buatLaporan(
            int pelaporId,
            Long kontenId,
            String alasan,
            String keterangan) {

        if (kontenId == null || kontenId <= 0) {
            throw new IllegalArgumentException(
                    "ID konten tidak valid"
            );
        }

        if (alasan == null || alasan.trim().isEmpty()) {
            throw new IllegalArgumentException(
                    "Alasan laporan wajib diisi"
            );
        }

        Pengguna pelapor = penggunaRepository.findById(pelaporId)
                .orElseThrow(() -> new IllegalArgumentException(
                        "Pengguna tidak ditemukan"
                ));

        if (!"MAHASISWA".equals(pelapor.getRole())
                && !"KONTRIBUTOR".equals(pelapor.getRole())) {

            throw new IllegalArgumentException(
                    "Hanya Mahasiswa dan Kontributor yang boleh melapor"
            );
        }

        if (laporanRepository.existsByPelaporIdAndKontenIdAndStatus(
                pelaporId, kontenId, "Baru")) {

            throw new IllegalArgumentException(
                    "Kamu sudah melaporkan konten ini"
            );
        }

        LaporanKonten laporan = new LaporanKonten(
                pelapor,
                kontenId,
                alasan.trim(),
                keterangan
        );

        return laporanRepository.save(laporan);
    }

    public List<LaporanKonten> semuaLaporan() {
        return laporanRepository.findAll();
    }

    public List<LaporanKonten> laporanBaru() {
        return laporanRepository.findByStatus("Baru");
    }
}