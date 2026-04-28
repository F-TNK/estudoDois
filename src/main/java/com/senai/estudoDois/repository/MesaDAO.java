/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.senai.estudoDois.repository;

import com.senai.estudoDois.model.MesaBean;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import org.springframework.stereotype.Repository;

/**
 *
 * @author ftana
 */
@Repository
public class MesaDAO {
    
    // executa função chamada do service
    public MesaBean buscarPorId(int id) {
        MesaBean mesa = null;

        try {
            Connection conn = Conexao.conectar();
            
            PreparedStatement stmt = conn.prepareStatement("SELECT * FROM mesa WHERE id = ?");
            stmt.setInt(1, id);
            ResultSet rs = stmt.executeQuery();
            
            if (rs.next()) {
                mesa = new MesaBean();
                mesa.setId(rs.getInt("id"));
                mesa.setNumeroMesa(rs.getInt("numero_mesa"));
                mesa.setStatus(rs.getString("status"));
            }
        } catch (Exception e) {
            e.printStackTrace();
        }

        return mesa;
    }
    
    
    // UPDATE do service pra mesa
    public void atualizarStatus(int id, String status) {
        try {
            Connection conn = Conexao.conectar();
            PreparedStatement stmt = conn.prepareStatement(
                "UPDATE mesa SET status = ? WHERE id = ?"
            );

            stmt.setString(1, status);
            stmt.setInt(2, id);
            
            stmt.executeUpdate();      //      !!! executeUpdate !!!
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
    
}