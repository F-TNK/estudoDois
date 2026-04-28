/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.senai.estudoDois.service;

import com.senai.estudoDois.model.MesaBean;
import com.senai.estudoDois.model.PedidoBean;
import com.senai.estudoDois.model.ProdutoBean;
import com.senai.estudoDois.repository.MesaDAO;
import com.senai.estudoDois.repository.PedidoDAO;
import com.senai.estudoDois.repository.ProdutoDAO;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

/**
 *
 * @author ftana
 */
@Service
public class PedidoService {

    @Autowired
    private PedidoDAO pedidoDAO;
    // cria um objeto pedidoService conectada a classe

    @Autowired
    private MesaDAO mesaDAO;

    @Autowired
    private ProdutoDAO produtoDAO;
    
    
    
    public void salvar(PedidoBean pedido) {

        // Busca mesa pelo id_mesa que vem com o objeto PEDIDO, no DAO
        // cria objeto mesa, chama getById com o id_mesa do objeto originado do JSON (getId_mesa)
        MesaBean mesa = mesaDAO.buscarPorId(pedido.getId_mesa());
        // Validacao se a mesa existe
        if (mesa == null) {
            System.out.println("Mesa não encontrada");
            return;
        }
        
        
        
        // Busca produto pelo id_produto que vem com o objeto PEDIDO
        ProdutoBean produto = produtoDAO.buscarPorId(pedido.getId_produto());
        if (produto == null) {
            System.out.println("Produto não encontrado");
            return;
        }
        // resgata o valor boolean no bean. "is" = getter boolean
        if (!produto.isDisponivel()) {
            System.out.println("Produto indisponível");
            return;
        }
        
        
        
        // stats: mudar se a mesa estiver registrada como livre
        // UPDATE
        if (mesa.getStatus().equals("Livre")) {
            mesaDAO.atualizarStatus(mesa.getId(), "Ocupada");
        }

        // salvaar --- Manda status pro banco
        pedido.setStatus("Preparando");
        pedidoDAO.salvar(pedido);
    }
}