/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Other/File.java to edit this template
 */
package com.mycompany.bioskop.service;

import com.mycompany.bioskop.exception.ValidasiException;
import com.mycompany.bioskop.model.Laporan;
import com.mycompany.bioskop.repository.LaporanRepository;
import java.sql.SQLException;
import java.time.LocalDate;
import java.util.List;

/**
 *
 * @author bill
 */
public class LaporanService {

    private final LaporanRepository repo;

    public LaporanService(LaporanRepository repo) {
        this.repo = repo;
    }

    public List<Laporan> getAllLaporan() throws SQLException {
        return repo.getAllLaporan();
    }

    public List<Laporan> getLaporan(LocalDate start, LocalDate end)
            throws ValidasiException, SQLException {

        if (start == null || end == null) {
            throw new ValidasiException("Tanggal harus diisi.");
        }

        if (end.isBefore(start)) {
            throw new ValidasiException(
                    "Tanggal akhir tidak boleh lebih awal dari tanggal awal."
            );
        }

        return repo.getLaporan(start, end);
    }
}
