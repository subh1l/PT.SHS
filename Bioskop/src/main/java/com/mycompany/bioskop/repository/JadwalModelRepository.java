/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Other/File.java to edit this template
 */
package com.mycompany.bioskop.repository;

import com.mycompany.bioskop.model.JadwalModel;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.time.LocalDate;
import java.time.LocalTime;
import java.util.ArrayList;
import java.util.List;

/**
 *
 * @author bill
 */
public class JadwalModelRepository {
    public List<JadwalModel> getAllJadwalModel() throws SQLException {
        List<JadwalModel> jadwalModels = new ArrayList<>();

        try (
                Connection conn = DatabaseUtil.getConnection(); PreparedStatement stmt = conn.prepareStatement(
                "SELECT * FROM jadwal_model"
        ); ResultSet rs = stmt.executeQuery()) {
            while (rs.next()) {
                JadwalModel jadwal = new JadwalModel(
                        rs.getInt("id_jadwal"),
                        rs.getString("judul"),
                        rs.getString("nama_studio"),
                        rs.getObject("tanggal", LocalDate.class),
                        rs.getObject("jam_mulai", LocalTime.class),
                        rs.getDouble("harga")
                );

                jadwalModels.add(jadwal);
            }
        }
        return jadwalModels;
    }
}
