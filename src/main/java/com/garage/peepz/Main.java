package com.garage.peepz;

import com.garage.peepz.model.Motor;

public class Main {
    public static void main(String[] args) {
        Motor motor = new Motor(1, "B 1234 XYZ", "Yamaha", "Sport", 2020, "Merah", 150);
        testMotor(motor);

        // ubahKapasitasMesin(motor, -15);

        // System.out.println("Kapasitas Mesin setelah diubah: " +
        // motor.getKapasitasMesin());

        try {
            Motor motor2 = new Motor(2, "B 1234 ABC", null, "Matic", 2021, "Hitam", 125);

            System.out.println(motor2.getMerk());
        } catch (IllegalArgumentException e) {
            System.out.println("Error: " + e.getMessage());
        }

    }

    public static void testMotor(Motor motor) {
        System.out.println("ID: " + motor.getId());
        System.out.println("Plat Nomor: " + motor.getPlatNomor());
        System.out.println("Merk: " + motor.getMerk());
        System.out.println("Tipe: " + motor.getTipe());
        System.out.println("Tahun: " + motor.getTahun());
        System.out.println("Warna: " + motor.getWarna());
        System.out.println("Kapasitas Mesin: " + motor.getKapasitasMesin());
    }

    public static void ubahKapasitasMesin(Motor motor, int kapasitasMesin) {

        try {
            motor.setKapasitasMesin(kapasitasMesin);
        } catch (IllegalArgumentException e) {
            // TODO: handle exception
            System.out.println("Error: " + e.getMessage());
        }

    }
}
