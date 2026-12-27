package com.kuliahin.kel6.model;

public class StandarFileUpload {

    private static final String[] EKSTENSI_DIIZINKAN = {".pdf", ".docx"};
    private static final long BATAS_UKURAN_BYTE = 10L * 1024L * 1024L;

    private String ekstensiDefault;
    private long ukuranMaksimumByte;

    public StandarFileUpload() {
        this.ekstensiDefault = ".pdf";
        this.ukuranMaksimumByte = BATAS_UKURAN_BYTE;
    }

    public StandarFileUpload(String ekstensiDefault, long ukuranMaksimumByte) {
        this.ekstensiDefault = ekstensiDefault;
        this.ukuranMaksimumByte = ukuranMaksimumByte;
    }

    public boolean isEkstensiValid(String namaFile) {
        if (namaFile == null) {
            return false;
        }
        String namaLower = namaFile.toLowerCase();
        for (int i = 0; i < EKSTENSI_DIIZINKAN.length; i++) {
            if (namaLower.endsWith(EKSTENSI_DIIZINKAN[i])) {
                return true;
            }
        }
        return false;
    }

    public boolean isUkuranValid(long ukuranByte) {
        return ukuranByte > 0L && ukuranByte <= this.ukuranMaksimumByte;
    }

    public boolean validasiFile(String namaFile, long ukuranByte) {
        return isEkstensiValid(namaFile) && isUkuranValid(ukuranByte);
    }

    public String getEkstensiDefault() {
        return this.ekstensiDefault;
    }

    public void setEkstensiDefault(String ekstensiDefault) {
        this.ekstensiDefault = ekstensiDefault;
    }

    public long getUkuranMaksimumByte() {
        return this.ukuranMaksimumByte;
    }

    public void setUkuranMaksimumByte(long ukuranMaksimumByte) {
        this.ukuranMaksimumByte = ukuranMaksimumByte;
    }
}