/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.java1;

import java.util.Scanner;

/**
 *
 * @author Valentina Marie Cobeña Zea
 */
public class E07 {

    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int numero;
        int cantidad = 0;
        int suma = 0;
        do {
            System.out.print("Ingrese un número positivo: ");
            numero = sc.nextInt();
            if (numero >= 0) {
                cantidad++;
                suma += numero;
            }
        } while (numero >= 0);
        System.out.println("Cantidad de números: " + cantidad);
        System.out.println("Suma total: " + suma); 
    }
}
