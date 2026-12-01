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

import com.mycompany.bioskop.entity.DetailPemesanan;

/**
 *
 * @author bill
 */
public class DetailPesananRepository {
    public List<DetailPemesanan> getDetailByPemesanan(int idPemesanan){
        try(
            Connection conn = DatabaseUtil.getConnection();
            PreparedStatement stmt = conn.prepareStatement(
                "SELECT * FROM detail_pemesanan WHERE id_pemesanan = ?"
            );
        ){
            stmt.setInt(1, idPemesanan);

            try(ResultSet rs = stmt.executeQuery()){
                List<DetailPemesanan> details = new ArrayList<>();

                while(rs.next()){
                    int idDetail = rs.getInt("id_detail");
                    int pemesanan = rs.getInt("id_pemesanan");
                    int jadwal = rs.getInt("id_jadwal");
                    int kursi = rs.getInt("id_kursi");
                    double harga = rs.getDouble("harga");

                    DetailPemesanan detail = new DetailPemesanan(
                        idDetail, pemesanan, jadwal, kursi, harga
                    );

                    details.add(detail);
                }

                return details;
            }
        }catch(SQLException e){
            e.printStackTrace();
            return List.of();
        }
    }
    
    public void addDetail(int pemesanan, int jadwal,
            int kursi, double harga) throws SQLException {

        String sql = "INSERT INTO detail_pemesanan "
                + "(id_pemesanan, id_jadwal, id_kursi, harga) "
                + "VALUES (?, ?, ?, ?)";

        try (Connection conn = DatabaseUtil.getConnection(); PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setInt(1, pemesanan);
            stmt.setInt(2, jadwal);
            stmt.setInt(3, kursi);
            stmt.setDouble(4, harga);

            stmt.executeUpdate();
        }
    }
}
