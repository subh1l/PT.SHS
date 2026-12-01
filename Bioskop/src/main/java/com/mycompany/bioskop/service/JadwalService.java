/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Other/File.java to edit this template
 */
package com.mycompany.bioskop.service;

import com.mycompany.bioskop.entity.Jadwal;
import com.mycompany.bioskop.exception.NotExistException;
import com.mycompany.bioskop.exception.ValidasiException;
import com.mycompany.bioskop.repository.FilmRepository;
import com.mycompany.bioskop.repository.JadwalRepository;
import com.mycompany.bioskop.repository.StudioRepository;
import java.sql.SQLException;
import java.time.LocalDate;
import java.time.LocalTime;
import java.time.ZoneId;
import java.util.Date;
import java.util.List;

/**
 *
 * @author bill
 */
public class JadwalService {

    private final JadwalRepository jadwalRepo;
    private final FilmRepository filmRepo;
    private final StudioRepository studioRepo;

    public JadwalService(JadwalRepository jadwalRepo,
            FilmRepository filmRepo, StudioRepository studioRepo) {
        this.jadwalRepo = jadwalRepo;
        this.filmRepo = filmRepo;
        this.studioRepo = studioRepo;
    }

    public void tambah(String idFilm, String idStudio, String harga,
            Date tgl, Date jam)
            throws ValidasiException, NotExistException, SQLException {

        int film;
        int studio;
        double price;

        try {
            film = Integer.parseInt(idFilm.trim());
        } catch (NumberFormatException | NullPointerException e) {
            throw new ValidasiException("ID film harus berupa angka.");
        }

        try {
            studio = Integer.parseInt(idStudio.trim());
        } catch (NumberFormatException | NullPointerException e) {
            throw new ValidasiException("ID studio harus berupa angka.");
        }

        try {
            price = Double.parseDouble(harga.trim());
        } catch (NumberFormatException | NullPointerException e) {
            throw new ValidasiException("Harga harus berupa angka.");
        }

        if (film <= 0) {
            throw new ValidasiException("ID film tidak valid.");
        }

        if (studio <= 0) {
            throw new ValidasiException("ID studio tidak valid.");
        }

        if (price <= 0) {
            throw new ValidasiException("Harga harus lebih dari 0.");
        }

        if (tgl == null || jam == null) {
            throw new ValidasiException("Tanggal dan jam harus diisi.");
        }

        if (filmRepo.getFilm(film) == null) {
            throw new NotExistException("Film tidak ditemukan.");
        }

        if (studioRepo.getStudio(studio) == null) {
            throw new NotExistException("Studio tidak ditemukan.");
        }

        LocalDate tanggal = tgl.toInstant()
                .atZone(ZoneId.systemDefault())
                .toLocalDate();

        LocalTime mulai = jam.toInstant()
                .atZone(ZoneId.systemDefault())
                .toLocalTime()
                .withSecond(0)
                .withNano(0);

        jadwalRepo.addJadwal(film, studio, tanggal, mulai, price);
    }
    
    public List<Jadwal> getAllJadwal() throws SQLException {
        return jadwalRepo.getAllJadwal();
    }
}
