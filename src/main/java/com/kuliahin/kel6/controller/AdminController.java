package com.kuliahin.kel6.controller;
import com.kuliahin.kel6.service.PengajuanKontributorService;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import com.kuliahin.kel6.model.PermohonanKontributor;
import com.kuliahin.kel6.repository.PermohonanKontributorRepository;
import com.kuliahin.kel6.dto.PengajuanResponse;
import org.springframework.web.bind.annotation.*;
import java.util.stream.Collectors;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/admin")
public class AdminController {

    private final PermohonanKontributorRepository permohonanRepository;
    private final PengajuanKontributorService pengajuanService;
    public AdminController(PermohonanKontributorRepository permohonanRepository, PengajuanKontributorService pengajuanService) {
        this.permohonanRepository = permohonanRepository;
        this.pengajuanService = pengajuanService;
    }

    @GetMapping("/test")
    public String testAdmin() {
        return "Akses Admin berhasil!";
    }

    @GetMapping("/pengajuan")
    public List<PengajuanResponse> daftarPengajuan() {
        return permohonanRepository.findAll().stream().map(p -> new PengajuanResponse(p.getId(),p.getMahasiswa().getNama(),p.getMahasiswa().getEmail(),p.getMahasiswa().getNim(),p.getStatus(),p.getAlasanPenolakan(),p.getTanggalPengajuan(),p.getTanggalDiproses())).collect(Collectors.toList());
    }
    @PostMapping("/pengajuan/{id}/setujui")
    public Map<String, String> setujuiPengajuan(
            @PathVariable Long id,
            Authentication authentication) {

        int adminId = (Integer) authentication.getPrincipal();

        pengajuanService.setujuiPengajuan(id, adminId);

        return Map.of(
                "message", "Pengajuan berhasil disetujui",
                "status", "Disetujui"
        );
    }
    @PostMapping("/pengajuan/{id}/tolak")
    public Map<String, String> tolakPengajuan(@PathVariable Long id, @RequestBody Map<String, String> request, Authentication authentication) {
        int adminId = (Integer) authentication.getPrincipal();
        String alasan = request.get("alasan");
        pengajuanService.tolakPengajuan(id, adminId, alasan);
        return Map.of("message", "Pengajuan berhasil ditolak", "status", "Ditolak");
    }
}