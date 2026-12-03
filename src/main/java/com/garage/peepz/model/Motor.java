package com.garage.peepz.model;

import java.time.Year;

public class Motor {
    private int id;
    private String platNomor;
    private String merk;
    private String tipe;
    private int tahun;
    private String warna;
    private int kapasitasMesin;

    public Motor(int id, String platNomor, String merk, String tipe, int tahun, String warna, int kapasitasMesin) {
        if (id <= 0) {
            throw new IllegalArgumentException("ID Tidak boleh negatif atau nol"); // langsung memberhentikan proses
        }
        this.id = id;

        if (platNomor == null || platNomor.isBlank()) {
            throw new IllegalArgumentException("Plat Nomor tidak boleh null atau kosong");
        }
        this.platNomor = platNomor;

        if (merk == null || merk.isBlank()) {
            throw new IllegalArgumentException("Merk tidak boleh null atau kosong");
        }
        this.merk = merk;
        this.tipe = tipe;

        if (tahun <= 1900) {
            throw new IllegalArgumentException("Tahun harus lebih dari 1900");
        } else if (tahun > Year.now().getValue()) {
            throw new IllegalArgumentException("Tahun tidak boleh lebih dari " + Year.now().getValue());
        }
        this.tahun = tahun;

        if (warna == null || warna.isBlank()) {
            throw new IllegalArgumentException("Warna tidak boleh null atau kosong");
        }
        this.warna = warna;

        this.setKapasitasMesin(kapasitasMesin); // Use setter to enforce validation
    }

    public int getId() {
        return id;
    }

    public String getPlatNomor() {
        return platNomor;
    }

    public String getMerk() {
        return merk;
    }

    public void setMerk(String merk) {
        this.merk = merk;
    }

    public String getTipe() {
        return tipe;
    }

    public void setTipe(String tipe) {
        this.tipe = tipe;
    }

    public int getTahun() {
        return tahun;
    }

    public void setTahun(int tahun) {
        this.tahun = tahun;
    }

    public String getWarna() {
        return warna;
    }

    public void setWarna(String warna) {
        this.warna = warna;
    }

    public int getKapasitasMesin() {

        return kapasitasMesin;
    }

    public void setKapasitasMesin(int kapasitasMesin) {
        if (kapasitasMesin <= 100) {
            throw new IllegalArgumentException("Kapasitas mesin harus lebih dari 100 cc");
        }
        this.kapasitasMesin = kapasitasMesin;
    }

}
