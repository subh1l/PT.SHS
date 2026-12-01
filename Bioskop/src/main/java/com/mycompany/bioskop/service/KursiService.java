/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Other/File.java to edit this template
 */
package com.mycompany.bioskop.service;

import com.mycompany.bioskop.entity.Kursi;
import com.mycompany.bioskop.repository.KursiRepository;
import java.sql.SQLException;
import java.util.List;

/**
 *
 * @author bill
 */
public class KursiService {

    private final KursiRepository repo;

    public KursiService(KursiRepository repo) {
        this.repo = repo;
    }

    public List<Kursi> getKursiByStudio(int idStudio)
            throws SQLException {
        return repo.getKursiByStudio(idStudio);
    }

    public List<Integer> getKursiTerisi(int idJadwal)
            throws SQLException {
        return repo.getKursiTerisi(idJadwal);
    }
}
