/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package mx.edu.itses.electricidad.aflda.promedios;

import java.util.Scanner;

/**
 *
 * @author ferlo
 */
public class Promedios {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int[] pruebas = new int[5]; 
        int suma = 0;

        for (int i = 0; i < pruebas.length; i++) {
            System.out.print("Ingrese la calificación de la prueba " + (i + 1) + ": ");
            pruebas[i] = sc.nextInt();
            suma += pruebas[i]; 
        }

        double promedio = (double) suma / pruebas.length;

        System.out.println("Calificaciones ingresadas:");
        for (int i = 0; i < pruebas.length; i++) {
            System.out.println("Prueba " + (i + 1) + ": " + pruebas[i]);
        }
        System.out.printf("Promedio del estudiante: " +  promedio);

    }
}

