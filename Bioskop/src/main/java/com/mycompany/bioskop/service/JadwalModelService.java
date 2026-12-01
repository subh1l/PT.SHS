/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Other/File.java to edit this template
 */
package com.mycompany.bioskop.service;

import com.mycompany.bioskop.model.JadwalModel;
import com.mycompany.bioskop.repository.JadwalModelRepository;
import java.sql.SQLException;
import java.util.List;

/**
 *
 * @author bill
 */
public class JadwalModelService {
    private final JadwalModelRepository jadwalModelRepo;

    public JadwalModelService(JadwalModelRepository jadwalModelRepo) {
        this.jadwalModelRepo = jadwalModelRepo;
    }

    public List<JadwalModel> getAllJadwal() throws SQLException {
        return jadwalModelRepo.getAllJadwalModel();
    }
}
