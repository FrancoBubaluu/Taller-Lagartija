/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.ejerciciolagartija;

/**
 *
 * @author franc
 */
public class Mosca extends Comida {
    private String color;
    
    public Mosca(String color){
        this.color = color;
    }
    
    @Override
    public int getValor() {
        if (this.color == "Verde") {
            super.valor = 2;
            return valor;
        } else if (this.color == "Azul") {
            super.valor = 1;
            return valor;
        }
        return 0;
    }
}
