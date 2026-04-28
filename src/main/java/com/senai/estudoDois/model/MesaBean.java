/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.senai.estudoDois.model;

/**
 *
 * @author ftana
 */
public class MesaBean {
    
    private int id;
    private int numeroMesa;
    private String status;

    public MesaBean() {
    }

    public MesaBean(int id, int numeroMesa, String status) {
        this.id = id;
        this.numeroMesa = numeroMesa;
        this.status = status;
    }

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public int getNumeroMesa() { return numeroMesa; }
    public void setNumeroMesa(int numeroMesa) { this.numeroMesa = numeroMesa; }

    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }
    
}
