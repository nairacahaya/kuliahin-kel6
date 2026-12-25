package com.kuliahin.kel6.controller;

import com.kuliahin.kel6.model.PermohonanKontributor;
import com.kuliahin.kel6.service.PengajuanKontributorService;

import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/api/pengajuan")
public class PengajuanKontributorController {

    private final PengajuanKontributorService pengajuanService;

    public PengajuanKontributorController(
            PengajuanKontributorService pengajuanService) {
        this.pengajuanService = pengajuanService;
    }

    @PostMapping
    public ResponseEntity<Map<String, String>> ajukan(
            Authentication authentication) {

        int penggunaId = (Integer) authentication.getPrincipal();

        PermohonanKontributor permohonan =
                pengajuanService.ajukan(penggunaId);

        return ResponseEntity.ok(Map.of(
                "message", "Pengajuan berhasil dikirim",
                "status", permohonan.getStatus()
        ));
    }
}