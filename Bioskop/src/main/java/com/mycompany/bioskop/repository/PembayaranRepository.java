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

import com.mycompany.bioskop.entity.Pembayaran;

/**
 *
 * @author bill
 */
public class PembayaranRepository {
    
    public Pembayaran getPembayaranByPemesanan(int idPemesanan){
        try(
            Connection conn = DatabaseUtil.getConnection();
            PreparedStatement stmt = conn.prepareStatement(
                "SELECT * FROM pembayaran WHERE id_pemesanan = ? ORDER BY id_pembayaran DESC LIMIT 1"
            );
        ){
            stmt.setInt(1, idPemesanan);

            try(ResultSet rs = stmt.executeQuery()){
                if(rs.next()){
                    int idPembayaran = rs.getInt("id_pembayaran");
                    int idPemesananDB = rs.getInt("id_pemesanan");
                    String metode = rs.getString("metode");
                    double jumlah = rs.getDouble("jumlah");
                    LocalDateTime tanggalBayar = rs.getObject("tanggal_bayar", LocalDateTime.class);
                    String status = rs.getString("status");

                    return new Pembayaran(
                        idPembayaran, idPemesananDB, metode,
                        jumlah, tanggalBayar, status
                    );
                }

                return new Pembayaran();
                }
            }catch(SQLException e){
                e.printStackTrace();
                return new Pembayaran();
            }
        }

    public void addPembayaran(int idPemesanan, String metode,
            double jumlah, LocalDateTime tanggalBayar, String status)
            throws SQLException {

        String sql = "INSERT INTO pembayaran "
                + "(id_pemesanan, metode, jumlah, tanggal_bayar, status) "
                + "VALUES (?, ?, ?, ?, ?)";

        try (Connection conn = DatabaseUtil.getConnection(); PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setInt(1, idPemesanan);
            stmt.setString(2, metode);
            stmt.setDouble(3, jumlah);
            stmt.setObject(4, tanggalBayar);
            stmt.setString(5, status);

            stmt.executeUpdate();
        }
    }
}
