/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.senai.estudoDois.repository;

import com.senai.estudoDois.model.ProdutoBean;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import org.springframework.stereotype.Repository;

/**
 *
 * @author ftana
 */
@Repository
public class ProdutoDAO {
    
    // executa o findById do Service (validacao)
    public ProdutoBean buscarPorId(int id) {
        ProdutoBean produto = null;

        try {
            Connection conn = Conexao.conectar();
            PreparedStatement stmt = conn.prepareStatement("SELECT * FROM produto WHERE id = ?");
            stmt.setInt(1, id);

            ResultSet rs = stmt.executeQuery();

            if (rs.next()) {
                produto = new ProdutoBean();
                produto.setId(rs.getInt("id"));
                produto.setNome(rs.getString("nome"));
                produto.setPreco(rs.getBigDecimal("preco"));
                produto.setDisponivel(rs.getBoolean("disponivel"));
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return produto;
    }
    
    
    
}