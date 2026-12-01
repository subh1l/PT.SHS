/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Other/File.java to edit this template
 */
package com.mycompany.bioskop.repository;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.time.LocalTime;
import java.util.ArrayList;
import java.util.List;

import com.mycompany.bioskop.entity.Jadwal;
import java.time.LocalDate;

/**
 *
 * @author bill
 */
public class JadwalRepository {
    public List<Jadwal> getAllJadwal() throws SQLException {
        List<Jadwal> jadwals = new ArrayList<>();

        try (
                Connection conn = DatabaseUtil.getConnection(); PreparedStatement stmt = conn.prepareStatement(
                "SELECT * FROM jadwal"
        ); ResultSet rs = stmt.executeQuery()) {
            while (rs.next()) {
                Jadwal jadwal = new Jadwal(
                        rs.getInt("id_jadwal"),
                        rs.getInt("id_film"),
                        rs.getInt("id_studio"),
                        rs.getObject("tanggal", LocalDate.class),
                        rs.getObject("jam_mulai", LocalTime.class),
                        rs.getDouble("harga")
                );

                jadwals.add(jadwal);
            }
        }

        return jadwals;
    }

    public Jadwal getJadwal(int id) {
        try (
                Connection conn = DatabaseUtil.getConnection(); PreparedStatement stmt = conn.prepareStatement(
                "SELECT * FROM jadwal WHERE id_jadwal = ?"
        )) {
            stmt.setInt(1, id);

            try (ResultSet rs = stmt.executeQuery()) {
                if (rs.next()) {
                    return new Jadwal(
                            rs.getInt("id_jadwal"),
                            rs.getInt("id_film"),
                            rs.getInt("id_studio"),
                            rs.getObject("tanggal", LocalDate.class),
                            rs.getObject("jam_mulai", LocalTime.class),
                            rs.getDouble("harga")
                    );
                }
            }

            return null;
        } catch (SQLException e) {
            e.printStackTrace();
            return null;
        }
    }

    public void addJadwal(int film, int studio, LocalDate tanggal,
            LocalTime mulai, double harga) throws SQLException {

        try (
                Connection conn = DatabaseUtil.getConnection(); PreparedStatement stmt = conn.prepareStatement(
                "INSERT INTO jadwal (id_film, id_studio, tanggal, jam_mulai, harga) VALUES (?, ?, ?, ?, ?)"
        )) {
            stmt.setInt(1, film);
            stmt.setInt(2, studio);
            stmt.setObject(3, tanggal);
            stmt.setObject(4, mulai);
            stmt.setDouble(5, harga);
            stmt.executeUpdate();
        }
    }
}
