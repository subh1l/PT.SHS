package com.mycompany.bioskop.service;

import com.mycompany.bioskop.exception.ValidasiException;
import com.mycompany.bioskop.entity.Film;
import com.mycompany.bioskop.exception.NotExistException;
import com.mycompany.bioskop.repository.FilmRepository;
import java.sql.SQLException;
import java.util.List;

public class FilmService {

    private final FilmRepository repo;

    public FilmService(FilmRepository repo) {
        this.repo = repo;
    }

    public void tambah(String judul, String genre, String durasiStr,
            String rating, String sinopsis, String status)
            throws ValidasiException, SQLException {

        validasi(judul, genre, durasiStr, rating, status);

        judul = judul.trim();

        if (repo.existsByJudul(judul)) {
            throw new ValidasiException("Film dengan judul ini sudah ada.");
        }

        int durasi = Integer.parseInt(durasiStr.trim());

        Film film = new Film(0, judul, genre, durasi, rating,
                sinopsis == null ? "" : sinopsis.trim(), status);

        repo.addFilm(film);
    }

    public void ubah(int id, String judul, String genre, String durasiStr,
            String rating, String sinopsis, String status)
            throws ValidasiException, NotExistException, SQLException {

        if (id <= 0) {
            throw new NotExistException("Pilih film terlebih dahulu.");
        }

        Film filmLama = repo.getFilm(id);

        if (filmLama == null || filmLama.getIdFilm() == 0) {
            throw new NotExistException("Film tidak ditemukan.");
        }

        validasi(judul, genre, durasiStr, rating, status);

        int durasi = Integer.parseInt(durasiStr.trim());

        Film film = new Film(id, judul.trim(), genre, durasi, rating,
                sinopsis == null ? "" : sinopsis.trim(), status);

        repo.updateFilm(film);
    }

    public void hapus(int id) throws NotExistException, SQLException {
        if (id <= 0) {
            throw new NotExistException("Pilih film terlebih dahulu.");
        }

        Film film = repo.getFilm(id);

        if (film == null || film.getIdFilm() == 0) {
            throw new NotExistException("Film tidak ditemukan.");
        }

        repo.deleteFilm(id);
    }
    
    public List<Film> getAllFilm() throws SQLException {
        return repo.getAllFilm();
    }

    public Film getFilm(int id) throws SQLException {
        return repo.getFilm(id);
    }

    private void validasi(String judul, String genre, String durasiStr,
            String rating, String status) throws ValidasiException {

        judul = judul == null ? "" : judul.trim();
        genre = genre == null ? "" : genre.trim();
        durasiStr = durasiStr == null ? "" : durasiStr.trim();

        if (judul.isEmpty()) {
            throw new ValidasiException("Judul tidak boleh kosong.");
        }

        if (judul.length() > 150) {
            throw new ValidasiException("Judul maksimal 150 karakter.");
        }

        if (genre == null || genre.isEmpty() || genre.equals("Pilih Genre")) {
            throw new ValidasiException("Pilih genre film.");
        }

        int durasi;

        try {
            durasi = Integer.parseInt(durasiStr);
        } catch (NumberFormatException e) {
            throw new ValidasiException("Durasi harus berupa angka.");
        }

        if (durasi <= 0 || durasi > 600) {
            throw new ValidasiException("Durasi harus 1-600 menit.");
        }

        if (rating == null || rating.equals("Pilih Rating")) {
            throw new ValidasiException("Pilih rating usia.");
        }

        if (!"Tayang".equals(status) && !"Segera".equals(status)) {
            throw new ValidasiException("Pilih status film.");
        }
    }
}
