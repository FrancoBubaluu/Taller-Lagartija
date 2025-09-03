/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.ejerciciolagartija;

/**
 *
 * @author franc
 */
public class EjercicioLagartija {
    public static void main(String[] args) {
        Lagartija lagartija1 = new Lagartija("Manuel");

        Mosca moscaVerde = new Mosca("Verde");
        Mosca moscaAzul = new Mosca("Azul");
        Dona dona = new Dona();
        
        System.out.println("Estado Inical: " + lagartija1.resultado());
        lagartija1.comer(moscaVerde);
        lagartija1.comer(moscaVerde);
        lagartija1.comer(moscaAzul);
        lagartija1.comer(moscaVerde);
        lagartija1.comer(dona);
        
        System.out.println("Estado actual: " + lagartija1.resultado());
        lagartija1.comer(moscaAzul);
        lagartija1.comer(moscaAzul);
        lagartija1.comer(moscaAzul);
        lagartija1.comer(moscaAzul);
        lagartija1.comer(moscaAzul);
        lagartija1.comer(moscaAzul);
      
        System.out.println("Estado final: " + lagartija1.resultado());
    }
}
