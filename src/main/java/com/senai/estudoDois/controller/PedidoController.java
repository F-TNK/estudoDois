/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.senai.estudoDois.controller;

import com.senai.estudoDois.model.PedidoBean;
import com.senai.estudoDois.service.PedidoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 *
 * @author ftana
 */
@RestController     // Define como uma classe que responde requisições da API
@RequestMapping("/api/pedidos") // Mapeia o caminho API
public class PedidoController {

    @Autowired
    private PedidoService pedidoService;
    // Função do Spring, cria um objeto pedidoService para usa-lo pra chaamar metodos
    // Faz o trabalho do "PedidoService pedidoService = new PedidoService();" automatico
    // com o molde herdado do Bean
    

    @PostMapping  // para metodo POST
                     // @RequestBody: JSON vira objeto, nesse caso PEDIDO
    public String criar(@RequestBody PedidoBean pedido) { 
        pedidoService.salvar(pedido);  // chama funcao do Service com objeto PEDIDO
        return "Pedido criado!";
    }
   
}