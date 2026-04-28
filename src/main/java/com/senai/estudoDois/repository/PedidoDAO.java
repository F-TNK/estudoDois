/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.senai.estudoDois.repository;

import com.senai.estudoDois.model.PedidoBean;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import org.springframework.stereotype.Repository;

/**
 *
 * @author ftana
 */
@Repository
public class PedidoDAO {
    
    public void salvar(PedidoBean pedido) {
        
        try {
            
            Connection conn = Conexao.conectar();
            PreparedStatement stmt = conn.prepareStatement(
                "INSERT INTO pedido (id_mesa, id_produto, quantidade, status) VALUES (?, ?, ?, ?)"
            );

            stmt.setInt(1, pedido.getId_mesa());
            stmt.setInt(2, pedido.getId_produto());
            stmt.setInt(3, pedido.getQuantidade());
            stmt.setString(4, pedido.getStatus());
            // preenche os ????, com os valores do objeto
            
            stmt.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
    
    
}