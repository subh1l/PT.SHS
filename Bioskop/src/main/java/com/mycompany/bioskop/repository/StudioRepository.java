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
import java.sql.Statement;

import com.mycompany.bioskop.entity.Studio;

/**
 *
 * @author bill
 */
public class StudioRepository {

    private final KursiRepository kursiRepository = new KursiRepository();

    public List<Studio> getAllStudio() {
        List<Studio> studios = new ArrayList<>();

        try (
                Connection conn = DatabaseUtil.getConnection(); PreparedStatement stmt = conn.prepareStatement("SELECT * FROM studio"); ResultSet rs = stmt.executeQuery()) {
            while (rs.next()) {
                studios.add(new Studio(
                        rs.getInt("id_studio"),
                        rs.getString("nama_studio"),
                        rs.getString("tipe"),
                        rs.getInt("kapasitas")
                ));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }

        return studios;
    }

    public Studio getStudio(int id) {
        String sql = "SELECT * FROM studio WHERE id_studio = ?";

        try (
                Connection conn = DatabaseUtil.getConnection(); PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setInt(1, id);

            try (ResultSet rs = stmt.executeQuery()) {
                if (rs.next()) {
                    return new Studio(
                            rs.getInt("id_studio"),
                            rs.getString("nama_studio"),
                            rs.getString("tipe"),
                            rs.getInt("kapasitas")
                    );
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }

        return null;
    }

    public void addStudio(String nama, String tipe, int kapasitas)
            throws SQLException {

        String sql = "INSERT INTO studio (nama_studio, tipe, kapasitas) VALUES (?, ?, ?)";

        int idStudio;

        try (
                Connection conn = DatabaseUtil.getConnection(); PreparedStatement stmt = conn.prepareStatement(
                sql, Statement.RETURN_GENERATED_KEYS
        )) {
            stmt.setString(1, nama);
            stmt.setString(2, tipe);
            stmt.setInt(3, kapasitas);
            stmt.executeUpdate();

            try (ResultSet rs = stmt.getGeneratedKeys()) {
                if (!rs.next()) {
                    throw new SQLException("ID studio gagal didapatkan.");
                }

                idStudio = rs.getInt(1);
            }
        }

        String[] baris = {"F", "A", "B", "C", "D", "E"};

        for (int i = 0; i < kapasitas; i++) {
            kursiRepository.addKursi(
                    idStudio,
                    baris[i / 8],
                    (i % 8) + 1
            );
        }
    }

    public void deleteStudio(int id) throws SQLException {
        String sql = "DELETE FROM studio WHERE id_studio = ?";

        try (
                Connection conn = DatabaseUtil.getConnection(); PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setInt(1, id);

            if (stmt.executeUpdate() == 0) {
                throw new SQLException("Studio tidak ditemukan.");
            }
        }
    }
}
