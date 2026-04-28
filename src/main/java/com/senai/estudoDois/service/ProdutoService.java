/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.senai.estudoDois.service;

import com.senai.estudoDois.model.ProdutoBean;
import com.senai.estudoDois.repository.ProdutoDAO;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

/**
 *
 * @author ftana
 */
@Service
public class ProdutoService {

    @Autowired
    private ProdutoDAO produtoDAO;
    
    public ProdutoBean buscarPorId(int id) {
        return produtoDAO.buscarPorId(id);
    }
    
    
    // ate agora nao existe validacao na busca do produto, mas o Service dele precisa ser feito
    // padroniza todas as classes e permite escalar o codigo (validacoes) no futuro
    // ate agora so cria o objeto produtoDAO para usa-lo para chamar funcao do DAO e retornar objeto
}