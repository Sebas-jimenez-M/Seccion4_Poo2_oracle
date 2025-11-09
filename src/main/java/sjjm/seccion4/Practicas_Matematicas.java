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
public class Practicas_Matematicas {
        public static void main(String[] args) {
        
          /*
    1. Escriba un programa que tome la base y altura de un triángulo y calcule y muestre la superficie de este utilizando la fórmula a 
continuación. 
 𝐴=1/2bh
    */
          Scanner sc = new Scanner(System.in);
          System.out.println("Introduce la base del triangulo: ");
          double b = sc.nextDouble();
          System.out.println("Introduce la altura del trinagulo: ");
          double h = sc.nextDouble();
          double area = (b*h)/2;
          System.out.println("El area de tu triangulo es: " + area);
          
          /*
          autobus
          */
          int capacidadbus = 45;
          System.out.println("Ingrese el numero de personas que iran al viaje:");
          int personas = sc.nextInt();
          double numbuese = personas/capacidadbus;
          int personasfurgoneta = personas/capacidadbus;
          System.out.println("Autobuses necesarios:" + numbuese);
          System.out.println("Personas que viajaran en furgonestas: " +personasfurgoneta );
          
          /*
          3 fromas my string="abc"
          
          
          String myString = "abc";
          String mystring = "a"+"b"+"c";
          //String myString = new String("abc");
          
          //2
          String s1 = "ABC";
          String s2 = new String("DEF");
          String s3 = "AB"+"C";
          
          //3
          String c1 = new String("Hola");
          String c2 = new String("Mundo");
          String c3 = c1+c2;
          System.out.println(c3);
          */
          
    }
}
