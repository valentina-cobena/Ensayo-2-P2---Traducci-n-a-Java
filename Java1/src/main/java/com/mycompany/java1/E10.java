
/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.java1;

import java.util.Scanner;

/**
 *
 * @author Valentina Marie Cobeña Zea
 */
public class E10 {

    public static void main(String[] args) {
         Scanner sc=new Scanner(System.in);
        int numero;
        int suma = 0;
        double promedio;
        for (int i = 1; i <= 10; i++) {
            System.out.print("Ingrese el número " + i + ": ");
            numero = sc.nextInt();
            suma += numero;
        }
        promedio = (double) suma / 10;
        System.out.println("Suma: " + suma);
        System.out.println("Promedio: " + promedio);
    }
}
