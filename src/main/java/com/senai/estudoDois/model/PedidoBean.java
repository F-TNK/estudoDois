/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.senai.estudoDois.model;

import java.sql.Date;

/**
 *
 * @author ftana
 */
public class PedidoBean {
    
    private int id;
    private int id_mesa;
    private int id_produto;
    private int quantidade;
    private String status;
    private Date data_hora;

    public PedidoBean() {
    }

//    public PedidoBean(int id, int id_mesa, int id_produto, int quantidade, String status, Date data_hora) {
//        this.id = id;
//        this.id_mesa = id_mesa;
//        this.id_produto = id_produto;
//        this.quantidade = quantidade;
//        this.status = status;
//        this.data_hora = data_hora;
//    }
    
    
    // API estava dando erro (cannot insert null in int).
    // Inteligencia superior disse que é pq o sistema precisaria ter somente o contrut. vazio
    

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public int getId_mesa() {
        return id_mesa;
    }

    public void setId_mesa(int id_mesa) {
        this.id_mesa = id_mesa;
    }

    public int getId_produto() {
        return id_produto;
    }

    public void setId_produto(int id_produto) {
        this.id_produto = id_produto;
    }

    public int getQuantidade() {
        return quantidade;
    }

    public void setQuantidade(int quantidade) {
        this.quantidade = quantidade;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public Date getData_hora() {
        return data_hora;
    }

    public void setData_hora(Date data_hora) {
        this.data_hora = data_hora;
    }

    

}
