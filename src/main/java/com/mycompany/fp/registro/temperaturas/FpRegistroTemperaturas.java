/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.fp.registro.temperaturas;

/**
 *
 * @author Jairo Mamallacta
 */
public class FpRegistroTemperaturas {
    public static void main(String[] args) {
        
       int Cuidades = 3;
       int Dias= 7;
       int Semanas = 2;
       
       double [][][] temperaturas = new double [Cuidades][Dias][Semanas];
       
       String [] cuidades = {"Puyo", "Tena", "Arajuno"};
       
       for (int c=0; c<Cuidades; c++){
        System.out.println("temperatura de " + cuidades [c]+ ":");
        for (int s= 0; s<Semanas ; s++){
            double suma= 0;
            for (int d=0; d<Dias; d++){
                suma +=  temperaturas [c][d][s] = 14 + Math.random()* 19;
              
            }
            double promedio = suma / Dias;
            System.out.printf("Semana %d: %.2f °C%n",(s + 1), promedio);
        }
    }
       
    }
}
