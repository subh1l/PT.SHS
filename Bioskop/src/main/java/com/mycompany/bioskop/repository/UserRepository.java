/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Other/File.java to edit this template
 */
package com.mycompany.bioskop.repository;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

import com.mycompany.bioskop.entity.User;

/**
 *
 * @author bill
 */
public class UserRepository {
    
    public User getUserByEmail(String email, String password) throws SQLException{
        try(
            Connection conn = DatabaseUtil.getConnection();
            PreparedStatement stmt = conn.prepareStatement("SELECT * FROM user WHERE email = ? AND password = ?");
        ){
            stmt.setString(1, email);
            stmt.setString(2, password);
            try(ResultSet rs = stmt.executeQuery()){
                if(rs.next()){
                    int idUser  = rs.getInt("id_user");
                    String nama = rs.getString("nama");
                    String role = rs.getString("role");
                    return new User(idUser, nama, email, password, role);
                }
            }
            return null;
        }
    }
    
    public void addUser(String nama, String email, String password, String role) throws SQLException {
        try (
                Connection conn = DatabaseUtil.getConnection(); 
                PreparedStatement stmt = conn.prepareStatement("INSERT INTO user (nama, email, password, role) VALUES (?, ?, ?, ?)") ;) {
            stmt.setString(1, nama);
            stmt.setString(2, email);
            stmt.setString(3, password);
            stmt.setString(4, role);

            stmt.executeUpdate();
        }
    }

    public boolean existsByEmail(String email) throws SQLException {
        try (
                Connection conn = DatabaseUtil.getConnection(); 
                PreparedStatement stmt = conn.prepareStatement("SELECT 1 FROM user WHERE email = ?")
                ) {
            stmt.setString(1, email);
            try (ResultSet rs = stmt.executeQuery()) {
                return rs.next();
            }
        }
    }
}
