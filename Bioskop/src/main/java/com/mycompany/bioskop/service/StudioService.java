/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Other/File.java to edit this template
 */
package com.mycompany.bioskop.service;

import com.mycompany.bioskop.entity.Studio;
import com.mycompany.bioskop.exception.NotExistException;
import com.mycompany.bioskop.exception.ValidasiException;
import com.mycompany.bioskop.repository.StudioRepository;
import java.sql.SQLException;
import java.util.List;

/**
 *
 * @author bill
 */
public class StudioService {

    private final StudioRepository repo;

    public StudioService(StudioRepository repo) {
        this.repo = repo;
    }

    public void tambah(String nama, String tipe, String kapasitasStr)
            throws ValidasiException, SQLException {

        nama = nama == null ? "" : nama.trim();
        tipe = tipe == null ? "" : tipe.trim();
        kapasitasStr = kapasitasStr == null ? "" : kapasitasStr.trim();

        if (nama.isEmpty()) {
            throw new ValidasiException("Nama studio tidak boleh kosong.");
        }

        if (nama.length() > 50) {
            throw new ValidasiException("Nama studio maksimal 50 karakter.");
        }

        if (!tipe.equals("Reguler")
                && !tipe.equals("Premium")
                && !tipe.equals("VIP")
                && !tipe.equals("IMAX")) {
            throw new ValidasiException("Pilih tipe studio yang valid.");
        }

        int kapasitas;

        try {
            kapasitas = Integer.parseInt(kapasitasStr);
        } catch (NumberFormatException e) {
            throw new ValidasiException("Kapasitas harus berupa angka.");
        }

        if (kapasitas < 1 || kapasitas > 48) {
            throw new ValidasiException("Kapasitas harus antara 1-48.");
        }

        repo.addStudio(nama, tipe, kapasitas);
    }
    
    public List<Studio> getAllStudio() throws SQLException {
        return repo.getAllStudio();
    }

    public void hapus(int id) throws NotExistException, SQLException {
        if (id <= 0) {
            throw new NotExistException("Pilih studio terlebih dahulu.");
        }

        Studio studio = repo.getStudio(id);

        if (studio == null || studio.getIdStudio() == 0) {
            throw new NotExistException("Studio tidak ditemukan.");
        }

        repo.deleteStudio(id);
    }
}
