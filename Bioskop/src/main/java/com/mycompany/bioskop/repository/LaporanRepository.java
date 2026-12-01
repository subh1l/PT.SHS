/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Other/File.java to edit this template
 */
package com.mycompany.bioskop.repository;

import com.mycompany.bioskop.model.Laporan;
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
public class LaporanRepository {
    public List<Laporan> getAllLaporan() throws SQLException {
        List<Laporan> reports = new ArrayList<>();

        try (
                Connection conn = DatabaseUtil.getConnection(); PreparedStatement stmt = conn.prepareStatement("SELECT * FROM laporan"); ResultSet rs = stmt.executeQuery()) {
            while (rs.next()) {
                Laporan laporan = new Laporan(
                        rs.getObject("tanggal", LocalDate.class),
                        rs.getString("film"),
                        rs.getString("studio"),
                        rs.getObject("jam_tayang", LocalTime.class),
                        rs.getInt("jumlah_tiket"),
                        rs.getDouble("total_harga")
                );

                reports.add(laporan);
            }
        }

        return reports;
    }
    
    public List<Laporan> getLaporan(LocalDate start, LocalDate end)
            throws SQLException {

        List<Laporan> reports = new ArrayList<>();

        try (
                Connection conn = DatabaseUtil.getConnection(); PreparedStatement stmt = conn.prepareStatement(
                "SELECT * FROM laporan WHERE tanggal >= ? AND tanggal <= ?"
        )) {
            stmt.setObject(1, start);
            stmt.setObject(2, end);

            try (ResultSet rs = stmt.executeQuery()) {
                while (rs.next()) {
                    Laporan laporan = new Laporan(
                            rs.getObject("tanggal", LocalDate.class),
                            rs.getString("film"),
                            rs.getString("studio"),
                            rs.getObject("jam_tayang", LocalTime.class),
                            rs.getInt("jumlah_tiket"),
                            rs.getDouble("total_harga")
                    );

                    reports.add(laporan);
                }
            }
        }

        return reports;
    }
}
