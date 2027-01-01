package com.kuliahin.kel6.service;

import com.kuliahin.kel6.model.KisiKisi;
import com.kuliahin.kel6.model.Konten;
import com.kuliahin.kel6.model.MateriKuliah;
import com.kuliahin.kel6.model.StandarFileUpload;
import java.util.ArrayList;
import java.util.List;
import org.springframework.stereotype.Service;

@Service
public class KontenService {

    private final List<Konten> daftarKonten = new ArrayList<>();
    private final StandarFileUpload standarUpload = new StandarFileUpload();
    private int nextId = 1;

    public List<Konten> getSemuaKonten() {
        return this.daftarKonten;
    }

    public MateriKuliah tambahMateriKuliah(
            String judul,
            String deskripsi,
            String namaFile,
            long ukuranByte,
            String mataKuliah,
            int pertemuanKe,
            String dosenPengampu) {

        if (!standarUpload.validasiFile(namaFile, ukuranByte)) {
            throw new IllegalArgumentException(
                    "File tidak valid. Gunakan .pdf atau .docx dengan ukuran maksimal 10 MB.");
        }

        String fileUrl = "/files/" + namaFile;
        MateriKuliah materi = new MateriKuliah(
                judul, deskripsi, namaFile, fileUrl, mataKuliah, pertemuanKe, dosenPengampu);
        materi.setIdKonten(this.nextId++);
        this.daftarKonten.add(materi);
        return materi;
    }

    public KisiKisi tambahKisiKisi(
            String judul,
            String deskripsi,
            String namaFile,
            long ukuranByte,
            String mataKuliah,
            String jenisUjian,
            int jumlahTopik) {

        if (!standarUpload.validasiFile(namaFile, ukuranByte)) {
            throw new IllegalArgumentException(
                    "File tidak valid. Gunakan .pdf atau .docx dengan ukuran maksimal 10 MB.");
        }

        String fileUrl = "/files/" + namaFile;
        KisiKisi kisiKisi = new KisiKisi(
                judul, deskripsi, namaFile, fileUrl, mataKuliah, jenisUjian, jumlahTopik);
        kisiKisi.setIdKonten(this.nextId++);
        this.daftarKonten.add(kisiKisi);
        return kisiKisi;
    }
}