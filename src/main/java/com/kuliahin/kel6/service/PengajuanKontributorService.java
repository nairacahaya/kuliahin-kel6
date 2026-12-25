package com.kuliahin.kel6.service;

import com.kuliahin.kel6.model.Mahasiswa;
import com.kuliahin.kel6.model.Pengguna;
import com.kuliahin.kel6.model.PermohonanKontributor;
import com.kuliahin.kel6.repository.PenggunaRepository;
import com.kuliahin.kel6.repository.PermohonanKontributorRepository;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.kuliahin.kel6.model.Admin;
import java.time.LocalDateTime;
@Service
public class PengajuanKontributorService {

    private final PenggunaRepository penggunaRepository;
    private final PermohonanKontributorRepository permohonanRepository;

    public PengajuanKontributorService(
            PenggunaRepository penggunaRepository,
            PermohonanKontributorRepository permohonanRepository) {

        this.penggunaRepository = penggunaRepository;
        this.permohonanRepository = permohonanRepository;
    }

    @Transactional
    public PermohonanKontributor ajukan(int penggunaId) {

        Pengguna pengguna = penggunaRepository.findById(penggunaId)
                .orElseThrow(() -> new IllegalArgumentException(
                        "Pengguna tidak ditemukan"
                ));

        if (!(pengguna instanceof Mahasiswa mahasiswa)) {
            throw new IllegalArgumentException(
                    "Hanya Mahasiswa yang boleh mengajukan Kontributor"
            );
        }

        if (permohonanRepository.existsByMahasiswaIdAndStatus(
                mahasiswa.getId(), "Menunggu")) {

            throw new IllegalArgumentException(
                    "Kamu masih memiliki pengajuan yang menunggu persetujuan"
            );
        }

        PermohonanKontributor permohonan =
                new PermohonanKontributor(mahasiswa);

        return permohonanRepository.save(permohonan);
    }
    @Transactional
    public void setujuiPengajuan(Long permohonanId, int adminId) {

        PermohonanKontributor permohonan = permohonanRepository
                .findById(permohonanId)
                .orElseThrow(() -> new IllegalArgumentException(
                        "Pengajuan tidak ditemukan"
                ));

        if (!"Menunggu".equalsIgnoreCase(permohonan.getStatus())) {
            throw new IllegalArgumentException(
                    "Pengajuan sudah diproses sebelumnya"
            );
        }

        Pengguna penggunaAdmin = penggunaRepository.findById(adminId)
                .orElseThrow(() -> new IllegalArgumentException(
                        "Admin tidak ditemukan"
                ));

        if (!(penggunaAdmin instanceof Admin admin)
                || !"ADMIN".equals(admin.getRole())) {
            throw new IllegalArgumentException(
                    "Hanya Admin yang boleh menyetujui pengajuan"
            );
        }

        Mahasiswa mahasiswa = permohonan.getMahasiswa();

        mahasiswa.setRoleAkses("KONTRIBUTOR");

        permohonan.setStatus("Disetujui");
        permohonan.setTanggalDiproses(LocalDateTime.now());
        permohonan.setAdminPemroses(admin);
        permohonan.setAlasanPenolakan(null);

        penggunaRepository.save(mahasiswa);
        permohonanRepository.save(permohonan);
    }
    @Transactional
    public void tolakPengajuan(Long permohonanId, int adminId, String alasan) {
        if (alasan == null || alasan.trim().isEmpty()) {
            throw new IllegalArgumentException(
                    "Alasan penolakan wajib diisi"
            );
        }

        PermohonanKontributor permohonan = permohonanRepository.findById(permohonanId).orElseThrow(() -> new IllegalArgumentException(
                        "Pengajuan tidak ditemukan"
                ));

        if (!"Menunggu".equalsIgnoreCase(permohonan.getStatus())) {
            throw new IllegalArgumentException(
                    "Pengajuan sudah diproses sebelumnya"
            );
        }

        Pengguna penggunaAdmin = penggunaRepository.findById(adminId).orElseThrow(() -> new IllegalArgumentException(
                        "Admin tidak ditemukan"
                ));

        if (!(penggunaAdmin instanceof Admin admin) || !"ADMIN".equals(admin.getRole())) {
            throw new IllegalArgumentException(
                    "Hanya Admin yang boleh menolak pengajuan"
            );
        }

        permohonan.setStatus("Ditolak");
        permohonan.setAlasanPenolakan(alasan.trim());
        permohonan.setTanggalDiproses(LocalDateTime.now());
        permohonan.setAdminPemroses(admin);

        permohonanRepository.save(permohonan);
    }
}