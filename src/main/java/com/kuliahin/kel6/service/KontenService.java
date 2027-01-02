package com.kuliahin.kel6.service;

import com.kuliahin.kel6.model.KisiKisi;
import com.kuliahin.kel6.model.Konten;
import com.kuliahin.kel6.model.MateriKuliah;
import com.kuliahin.kel6.model.StandarFileUpload;
import com.kuliahin.kel6.repository.KontenRepository;
import java.util.List;
import org.springframework.stereotype.Service;

@Service
public class KontenService {

    private final KontenRepository kontenRepository;
    private final StandarFileUpload standarUpload = new StandarFileUpload();

    public KontenService(KontenRepository kontenRepository) {
        this.kontenRepository = kontenRepository;
    }

    public List<Konten> getSemuaKonten() {
        return kontenRepository.findAll();
    }

    public MateriKuliah tambahMateriKuliah(
            String judul,
            String deskripsi,
            String namaFile,
            long ukuranByte,
            String mataKuliah,
            String jenisMateri,
            int semester) {

        if (!standarUpload.validasiFile(namaFile, ukuranByte)) {
            throw new IllegalArgumentException(
                    "File tidak valid. Gunakan .pdf atau .docx dengan ukuran maksimal 10 MB.");
        }

        String fileUrl = "/uploads/" + namaFile;
        MateriKuliah materi = new MateriKuliah(
                judul, deskripsi, namaFile, fileUrl, mataKuliah, jenisMateri, semester);
        return kontenRepository.save(materi);
    }

    public KisiKisi tambahKisiKisi(
            String judul,
            String deskripsi,
            String namaFile,
            long ukuranByte,
            String mataKuliah,
            String jenisUjian,
            String tahunAkademik) {

        if (!standarUpload.validasiFile(namaFile, ukuranByte)) {
            throw new IllegalArgumentException(
                    "File tidak valid. Gunakan .pdf atau .docx dengan ukuran maksimal 10 MB.");
        }

        String fileUrl = "/uploads/" + namaFile;
        KisiKisi kisiKisi = new KisiKisi(
                judul, deskripsi, namaFile, fileUrl, mataKuliah, jenisUjian, tahunAkademik);
        return kontenRepository.save(kisiKisi);
    }
}