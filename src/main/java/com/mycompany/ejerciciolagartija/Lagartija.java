/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.ejerciciolagartija;

/**
 *
 * @author franc
 */
public class Lagartija {
    private int estomago;
    private String Nombre;
    
    public Lagartija(String nombre) {
        this.Nombre = nombre;
        this.estomago = 0;
    }
    
    public void comer(Comida comida) {
        this.estomago += comida.getValor();
    }
    
    public int getEstomago() {
        return estomago;
    }
    
    public String hambre() {
        if (estomago >= 10) {
            return "Esta llena.";
        } else if (estomago < 10){
            return "Aún tiene hambre.";
        }
        return "";
    }
    
    public String vida() {
        if (estomago >= 0) {
            return "Esta viva.";
        } else if (estomago < 0) {
            return "Esta muerta";
        }
        return "";
    }
    
    public String resultado() {
        String estadoVida = vida();
        String estadoHambre = hambre();
        int estadoEstomago = getEstomago();
        return "La lagartija: " + Nombre + " (" + estadoVida + ", " + estadoHambre + " y su estomago: " + estadoEstomago + ")";
    }
    
}
