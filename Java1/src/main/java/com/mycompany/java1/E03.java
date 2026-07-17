/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.java1;

import java.util.Scanner;

/**
 *
 * @author Valentina Marie Cobeña Zea
 */
public class E03 {

    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int edad;
        System.out.print("Ingrese su edad: ");
        edad = sc.nextInt();
        if (edad >= 18) {
            System.out.println("Es mayor de edad.");
        }  
    }
}
