/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Other/File.java to edit this template
 */
package com.mycompany.bioskop.repository;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.time.LocalDateTime;

import com.mycompany.bioskop.entity.Pemesanan;

/**
 *
 * @author bill
 */
public class PemesananRepository {

    public Pemesanan getPemesanan(int id){
        try(
            Connection conn = DatabaseUtil.getConnection();
            PreparedStatement stmt = conn.prepareStatement("SELECT * FROM pemesanan WHERE id_pemesanan = ?");
        ){
            stmt.setInt(1, id);
            try(ResultSet rs = stmt.executeQuery()){
                if(rs.next()){
                    int idPemesanan = rs.getInt("id_pemesanan");
                    int idUser = rs.getInt("id_user");
                    int idJadwal = rs.getInt("id_jadwal");
                    LocalDateTime tanggalPesan = rs.getObject("tanggal_pesan", LocalDateTime.class);
                    double totalHarga = rs.getDouble("total_harga");
                    String status = rs.getString("status");

                    return new Pemesanan(idPemesanan, idUser, idJadwal, tanggalPesan, totalHarga, status);
                }
            }
            return new Pemesanan();
        }catch(SQLException e){
            e.printStackTrace();
            return new Pemesanan();
        }
    }

    public int addPemesanan(int idUser, int idJadwal,
            LocalDateTime tanggalPesan, double totalHarga, String status)
            throws SQLException {

        String sql = "INSERT INTO pemesanan "
                + "(id_user, id_jadwal, tanggal_pesan, total_harga, status) "
                + "VALUES (?, ?, ?, ?, ?)";

        try (Connection conn = DatabaseUtil.getConnection(); PreparedStatement stmt = conn.prepareStatement(
                sql, java.sql.Statement.RETURN_GENERATED_KEYS)) {

            stmt.setInt(1, idUser);
            stmt.setInt(2, idJadwal);
            stmt.setObject(3, tanggalPesan);
            stmt.setDouble(4, totalHarga);
            stmt.setString(5, status);

            stmt.executeUpdate();

            try (ResultSet rs = stmt.getGeneratedKeys()) {
                if (rs.next()) {
                    return rs.getInt(1);
                }
            }

            throw new SQLException("ID pemesanan gagal dibuat.");
        }
    }
}
