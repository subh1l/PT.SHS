/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Other/File.java to edit this template
 */
package com.mycompany.bioskop.repository;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import com.mycompany.bioskop.entity.Kursi;

/**
 *
 * @author bill
 */
public class KursiRepository {

    public Kursi getKursi(int id) {
        String sql = "SELECT * FROM kursi WHERE id_kursi = ?";

        try (
                Connection conn = DatabaseUtil.getConnection(); PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setInt(1, id);

            try (ResultSet rs = stmt.executeQuery()) {
                if (rs.next()) {
                    return new Kursi(
                            rs.getInt("id_kursi"),
                            rs.getInt("id_studio"),
                            rs.getString("baris"),
                            rs.getInt("nomor")
                    );
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }

        return null;
    }
    
    public List<Kursi> getKursiByStudio(int idStudio) throws SQLException {
        List<Kursi> kursis = new ArrayList<>();

        String sql = "SELECT * FROM kursi WHERE id_studio = ?";

        try (
                Connection conn = DatabaseUtil.getConnection(); PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setInt(1, idStudio);

            try (ResultSet rs = stmt.executeQuery()) {
                while (rs.next()) {
                    kursis.add(new Kursi(
                            rs.getInt("id_kursi"),
                            rs.getInt("id_studio"),
                            rs.getString("baris"),
                            rs.getInt("nomor")
                    ));
                }
            }
        }

        return kursis;
    }
    
    public List<Integer> getKursiTerisi(int idJadwal) throws SQLException {
        List<Integer> kursiTerisi = new ArrayList<>();

        String sql = "SELECT DISTINCT d.id_kursi "
                + "FROM detail_pemesanan d "
                + "JOIN pemesanan p ON p.id_pemesanan = d.id_pemesanan "
                + "WHERE d.id_jadwal = ? "
                + "AND COALESCE(p.status, 'Pending') <> 'Gagal'";

        try (
                Connection conn = DatabaseUtil.getConnection(); PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setInt(1, idJadwal);

            try (ResultSet rs = stmt.executeQuery()) {
                while (rs.next()) {
                    kursiTerisi.add(rs.getInt("id_kursi"));
                }
            }
        }

        return kursiTerisi;
    }

    public void addKursi(int idStudio, String baris, int nomor)
            throws SQLException {

        String sql = "INSERT INTO kursi (id_studio, baris, nomor) VALUES (?, ?, ?)";

        try (
                Connection conn = DatabaseUtil.getConnection(); PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setInt(1, idStudio);
            stmt.setString(2, baris);
            stmt.setInt(3, nomor);
            stmt.executeUpdate();
        }
    }
}
