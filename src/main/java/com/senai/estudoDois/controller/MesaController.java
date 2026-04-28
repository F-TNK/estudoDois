/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.senai.estudoDois.controller;

import com.senai.estudoDois.model.MesaBean;
import com.senai.estudoDois.service.MesaService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 *
 * @author ftana
 */
@RestController              // Define como uma classe que responde requisições da API
@RequestMapping("/api/mesas") // Mapeia o caminho API
public class MesaController {

    @Autowired
    private MesaService mesaService;
    // Função do Spring, cria um objeto mesaService para usa-lo pra chaamar metodos
    // Faz o trabalho do "MesaService mesaService = new MesaService();" automatico
    // com o molde herdado do Bean
    
    
    @GetMapping("/{id}")  // metodo GET
    public MesaBean buscar(@PathVariable int id) {
        return mesaService.buscarPorId(id);
    }
    
}