/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.java1;

import java.util.Scanner;

/**
 *
 * @author Valentina Marie Cobeña Zea
 */
public class E04 {

    public static void main(String[] args) {
          Scanner sc=new Scanner(System.in);
        double nota;
        System.out.print("Ingrese la nota: ");
        nota = sc.nextDouble();
        if (nota >= 7) {
            System.out.println("Aprobado");
        } else {
            System.out.println("Reprobado");
        } 
    }
}
