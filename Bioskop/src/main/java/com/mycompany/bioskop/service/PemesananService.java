/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Other/File.java to edit this template
 */
package com.mycompany.bioskop.service;

import com.mycompany.bioskop.entity.Kursi;
import com.mycompany.bioskop.repository.DetailPesananRepository;
import com.mycompany.bioskop.repository.PembayaranRepository;
import com.mycompany.bioskop.repository.PemesananRepository;
import java.sql.SQLException;
import java.time.LocalDateTime;
import java.util.List;

/**
 *
 * @author bill
 */
public class PemesananService {

    private final PemesananRepository pemesananRepo;
    private final DetailPesananRepository detailRepo;
    private final PembayaranRepository pembayaranRepo;

    public PemesananService(
            PemesananRepository pemesananRepo,
            DetailPesananRepository detailRepo,
            PembayaranRepository pembayaranRepo) {

        this.pemesananRepo = pemesananRepo;
        this.detailRepo = detailRepo;
        this.pembayaranRepo = pembayaranRepo;
    }

    public void simpanPemesanan(int idUser, int idJadwal,
            List<Kursi> kursiDipilih, double harga, String metode)
            throws SQLException {

        double total = harga * kursiDipilih.size();
        LocalDateTime sekarang = LocalDateTime.now();

        int idPemesanan = pemesananRepo.addPemesanan(
                idUser, idJadwal, sekarang, total, "Sukses"
        );

        for (Kursi kursi : kursiDipilih) {
            detailRepo.addDetail(
                    idPemesanan,
                    idJadwal,
                    kursi.getIdKursi(),
                    harga
            );
        }

        pembayaranRepo.addPembayaran(
                idPemesanan,
                metode,
                total,
                sekarang,
                "Sukses"
        );
    }
}
