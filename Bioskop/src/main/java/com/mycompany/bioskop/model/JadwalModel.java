/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Other/File.java to edit this template
 */
package com.mycompany.bioskop.model;

import java.time.LocalDate;
import java.time.LocalTime;

/**
 *
 * @author bill
 */
public class JadwalModel {
    private int id;
    private String judul;
    private String namaStudio;
    private LocalDate tanggal;
    private LocalTime jamMulai;
    private double harga;

    public JadwalModel() {
    }

    public JadwalModel(int id, String judul, String namaStudio, LocalDate tanggal, LocalTime jamMulai, double harga) {
        this.id = id;
        this.judul = judul;
        this.namaStudio = namaStudio;
        this.tanggal = tanggal;
        this.jamMulai = jamMulai;
        this.harga = harga;
    }

    public double getHarga() {
        return harga;
    }

    public int getId() {
        return id;
    }

    public LocalTime getJamMulai() {
        return jamMulai;
    }

    public String getJudul() {
        return judul;
    }

    public String getNamaStudio() {
        return namaStudio;
    }

    public LocalDate getTanggal() {
        return tanggal;
    }

    public void setHarga(double harga) {
        this.harga = harga;
    }

    public void setId(int id) {
        this.id = id;
    }

    public void setJamMulai(LocalTime jamMulai) {
        this.jamMulai = jamMulai;
    }

    public void setJudul(String judul) {
        this.judul = judul;
    }

    public void setNamaStudio(String namaStudio) {
        this.namaStudio = namaStudio;
    }

    public void setTanggal(LocalDate tanggal) {
        this.tanggal = tanggal;
    }    
}
