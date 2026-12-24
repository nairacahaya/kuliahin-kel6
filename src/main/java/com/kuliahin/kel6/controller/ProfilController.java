package com.kuliahin.kel6.controller;

import com.kuliahin.kel6.dto.ProfilResponse;
import com.kuliahin.kel6.dto.UpdateProfilRequest;
import com.kuliahin.kel6.service.ProfilService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.Map;

@RestController
@RequestMapping("/api/profil")
public class ProfilController {

    private final ProfilService profilService;

    public ProfilController(ProfilService profilService) {
        this.profilService = profilService;
    }

    @GetMapping
    public ResponseEntity<ProfilResponse> getProfil(Authentication authentication) {
        int userId = (int) authentication.getPrincipal();
        return ResponseEntity.ok(profilService.getProfil(userId));
    }

    @PutMapping
    public ResponseEntity <Map<String, Object>> updateProfil(
            Authentication authentication,
            @Valid @RequestBody UpdateProfilRequest request) {

        int userId = (int) authentication.getPrincipal();
        ProfilResponse updated = profilService.updateProfil(userId, request);

        Map<String, Object> response = new HashMap<>();
        response.put("message", "Profil berhasil diperbarui.");
        response.put("data", updated);

        return ResponseEntity.ok(response);
    }
}
