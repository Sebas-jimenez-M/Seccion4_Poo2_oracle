/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package sjjm.seccion4;

import java.util.Scanner;

/**
 *
 * @author sebai
 */
public class GalToLisScanner {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        double litros = 3.785;
        System.out.println("Ingrese el numero de galones:");
         double gallones = sc.nextDouble();
         double total = litros*gallones;
         System.out.println(gallones + " gallones es igual a : " + total + " litros");
         
         /*
         parte 4. Describa tres maneras en que puede 
         probar el programa que convierte galones a litros. 
         1. pues se puede probar con valores decimales
         2. probar con 0
         3. probar introduciendo valores negativos
         */
    }
}
