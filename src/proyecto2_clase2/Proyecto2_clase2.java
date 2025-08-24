/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package proyecto2_clase2;

import java.util.Scanner;

/**
 *
 * @author JOSE
 */
public class Proyecto2_clase2 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
        Scanner sc = new Scanner(System.in);
        int n1, n2, n3, suma;
        System.out.println("Ingresar número 1: ");
        n1 = sc.nextInt();
        System.out.println("Ingresar numero 2: ");
        n2 = sc.nextInt();
        System.out.println("Ingresar numero 2: ");
        n3 = sc.nextInt();
        //Operacion de Suma
        suma = n1 + n2 + n3;
        System.out.println("La suma es: " + suma);
    }
    
}
