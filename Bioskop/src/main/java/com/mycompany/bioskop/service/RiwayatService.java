/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Other/File.java to edit this template
 */
package com.mycompany.bioskop.service;

import com.mycompany.bioskop.model.Riwayat;
import com.mycompany.bioskop.repository.RiwayatRepository;
import java.sql.SQLException;
import java.util.List;

/**
 *
 * @author bill
 */
public class RiwayatService {

    private final RiwayatRepository repository;

    public RiwayatService(RiwayatRepository repository) {
        this.repository = repository;
    }

    public List<Riwayat> getRiwayatByUser(int idUser)
            throws SQLException {
        return repository.getRiwayatByUser(idUser);
    }
}
