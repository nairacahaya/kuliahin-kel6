package com.kuliahin.kel6.controller;

import com.kuliahin.kel6.model.KisiKisi;
import com.kuliahin.kel6.model.Konten;
import com.kuliahin.kel6.model.MateriKuliah;
import com.kuliahin.kel6.service.KontenService;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/konten")
public class KontenController {

    private final KontenService kontenService;

    public KontenController(KontenService kontenService) {
        this.kontenService = kontenService;
    }

    @GetMapping
    public ResponseEntity getSemuaKonten() {
        List<Konten> daftar = kontenService.getSemuaKonten();
        return ResponseEntity.ok(daftar);
    }

    @PostMapping(value = "/materi", consumes = MediaType.MULTIPART_FORM_DATA_VALUE)
    public ResponseEntity uploadMateri(
            @RequestParam String judul,
            @RequestParam String deskripsi,
            @RequestParam String mataKuliah,
            @RequestParam int pertemuanKe,
            @RequestParam String dosenPengampu,
            @RequestParam("file") MultipartFile file) {

        Map<String, Object> response = new HashMap<>();
        try {
            String namaFile = file.getOriginalFilename() != null ? file.getOriginalFilename() : "";
            MateriKuliah hasil = kontenService.tambahMateriKuliah(
                    judul,
                    deskripsi,
                    namaFile,
                    file.getSize(),
                    mataKuliah,
                    pertemuanKe,
                    dosenPengampu
            );

            response.put("message", "Materi kuliah berhasil diunggah.");
            response.put("data", hasil);
            return ResponseEntity.status(HttpStatus.CREATED).body(response);
        } catch (IllegalArgumentException ex) {
            response.put("message", ex.getMessage());
            return ResponseEntity.badRequest().body(response);
        }
    }

    @PostMapping(value = "/kisi-kisi", consumes = MediaType.MULTIPART_FORM_DATA_VALUE)
    public ResponseEntity uploadKisiKisi(
            @RequestParam String judul,
            @RequestParam String deskripsi,
            @RequestParam String mataKuliah,
            @RequestParam String jenisUjian,
            @RequestParam int jumlahTopik,
            @RequestParam("file") MultipartFile file) {

        Map<String, Object> response = new HashMap<>();
        try {
            String namaFile = file.getOriginalFilename() != null ? file.getOriginalFilename() : "";
            KisiKisi hasil = kontenService.tambahKisiKisi(
                    judul,
                    deskripsi,
                    namaFile,
                    file.getSize(),
                    mataKuliah,
                    jenisUjian,
                    jumlahTopik
            );

            response.put("message", "Kisi-kisi berhasil diunggah.");
            response.put("data", hasil);
            return ResponseEntity.status(HttpStatus.CREATED).body(response);
        } catch (IllegalArgumentException ex) {
            response.put("message", ex.getMessage());
            return ResponseEntity.badRequest().body(response);
        }
    }
}