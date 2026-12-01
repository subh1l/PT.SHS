/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Other/File.java to edit this template
 */
package com.mycompany.bioskop.service;

import com.mycompany.bioskop.entity.DetailPemesanan;
import com.mycompany.bioskop.entity.Film;
import com.mycompany.bioskop.entity.Jadwal;
import com.mycompany.bioskop.entity.Kursi;
import com.mycompany.bioskop.entity.Pembayaran;
import com.mycompany.bioskop.entity.Pemesanan;
import com.mycompany.bioskop.entity.Studio;
import com.mycompany.bioskop.repository.DetailPesananRepository;
import com.mycompany.bioskop.repository.FilmRepository;
import com.mycompany.bioskop.repository.JadwalRepository;
import com.mycompany.bioskop.repository.KursiRepository;
import com.mycompany.bioskop.repository.PembayaranRepository;
import com.mycompany.bioskop.repository.PemesananRepository;
import com.mycompany.bioskop.repository.StudioRepository;
import java.util.List;

/**
 *
 * @author bill
 */
public class TicketService {

    private final PemesananRepository pemesananRepo = new PemesananRepository();
    private final JadwalRepository jadwalRepo = new JadwalRepository();
    private final FilmRepository filmRepo = new FilmRepository();
    private final StudioRepository studioRepo = new StudioRepository();
    private final DetailPesananRepository detailRepo = new DetailPesananRepository();
    private final KursiRepository kursiRepo = new KursiRepository();
    private final PembayaranRepository pembayaranRepo = new PembayaranRepository();

    public Pemesanan getPemesanan(int id) {
        return pemesananRepo.getPemesanan(id);
    }

    public Jadwal getJadwal(int id) {
        return jadwalRepo.getJadwal(id);
    }

    public Film getFilm(int id) {
        return filmRepo.getFilm(id);
    }

    public Studio getStudio(int id) {
        return studioRepo.getStudio(id);
    }

    public List<DetailPemesanan> getDetailByPemesanan(int id) {
        return detailRepo.getDetailByPemesanan(id);
    }

    public Kursi getKursi(int id) {
        return kursiRepo.getKursi(id);
    }

    public Pembayaran getPembayaranByPemesanan(int id) {
        return pembayaranRepo.getPembayaranByPemesanan(id);
    }
}
