/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.java1;

import java.util.Scanner;

/**
 *
 * @author Valentina Marie Cobeña Zea
 */
public class E02 {

    public static void main(String[] args) {
          Scanner sc=new Scanner(System.in);
        int numero1, numero2;
        System.out.print("Ingrese el primer número: ");
        numero1 = sc.nextInt();
        System.out.print("Ingrese el segundo número: ");
        numero2 = sc.nextInt();
        System.out.println("Suma: " + (numero1 + numero2));
        System.out.println("Resta: " + (numero1 - numero2));
        System.out.println("Multiplicación: " + (numero1 * numero2));
         if (numero2 != 0) {
            System.out.println("División: " + ((double) numero1 / numero2));
            System.out.println("Residuo: " + (numero1 % numero2));
        } else {
            System.out.println("No se puede dividir para cero.");
        }
    }
}
