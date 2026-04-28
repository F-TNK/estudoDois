/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.senai.estudoDois.service;

import com.senai.estudoDois.model.MesaBean;
import com.senai.estudoDois.repository.MesaDAO;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

/**
 *
 * @author ftana
 */
@Service
public class MesaService {

    @Autowired
    private MesaDAO mesaDAO;
    
    
    public MesaBean buscarPorId(int id) {
        return mesaDAO.buscarPorId(id);
    }
    
    public void atualizarStatus(int id, String status) {
        mesaDAO.atualizarStatus(id, status);
    }
    
    
}