/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package mx.edu.itses.electricidad.aflda.lamatriz;

import java.util.Scanner;

/**
 *
 * @author ferlo
 */
public class LaMatriz {

    public static void main(String[] args) {
        
        int option = 0;
        int[][] A = new int [2][2]; 
        int[][] B = new int [2][2]; 
        
        Scanner sc = new Scanner(System.in);
        
        while (option != 5){
            System.out.println("Opcion 1: Ingresar arreglo A");
            System.out.println("Opcion 2: Ingreasr arreglo B");
            System.out.println("Opcion 3: Mostrar A + B");
            System.out.println("Opcion 4: Mostrar A - B");
            System.out.println("Opcion 5: Mostrar A * B");
            System.out.println("Opcion 6: Salir");
            
            
            try{
                option = sc.nextInt();
            }catch(Exception e){
                System.out.println("Error!, no es valido");
                sc.nextLine();
            }
            
            switch(option){
                
                case 1:
                    System.out.println("Ingresa los valores para el arreglo A: ");
                    ingresar(sc, A);
                    
                    break;
                    
                case 2:
                    System.out.println("Ingresa los valores para el arreglo B: ");
                    ingresar(sc, B);
                    
                    break;
                    
                case 3:
                    System.out.println("El resultado de la suma de las matrices");
                    mostrar(sumar(A, B));
                    break;
                    
                case 4:
                    System.out.println("El resultado de la resta de las matrices");
                    mostrar(restar(A, B));
                    
                    break;
                    
                case 5:
                    System.out.println("La multiplicacion de las matrices");
                    mostrar(multiplica(A,B));
                    break;
                    
                case 6:
                   System.out.println("Adios");
                    
                    break;
                    
                default:
                    System.out.println("Opción no valida");
                    
                    break;
             
            }
                    
            }            
                    
    }
        public static void ingresar(Scanner sc, int[][] matriz) {
        for (int i = 0; i < matriz.length; i++) {
            for (int j = 0; j < matriz[i].length; j++) {
                System.out.print("Elemento [" + i + "][" + j + "]: ");
                matriz[i][j] = sc.nextInt();
            }
        }
    }
        
        public static int[][] sumar(int[][] A, int[][] B) {
        int[][] resultado = new int[A.length][A[0].length];
        for (int i = 0; i < A.length; i++) {
            for (int j = 0; j < A[i].length; j++) {
                resultado[i][j] = A[i][j] + B[i][j];
            }
        }
        return resultado;
    }
        public static int[][] restar(int[][] A, int[][] B) {
        int[][] resultado = new int[A.length][A[0].length];
        for (int i = 0; i < A.length; i++) {
            for (int j = 0; j < A[i].length; j++) {
                resultado[i][j] = A[i][j] - B[i][j];
            }
        }
        return resultado;
    }
            public static int[][] multiplica(int[][] A, int[][] B) {
        int[][] resultado = new int[2][2];
        for (int i = 0; i < 2; i++) {
            for (int j = 0; j < 2; j++) {
                resultado[i][j] = A[i][0] * B[0][j] + A[i][1] * B[1][j];
            }
        }
        return resultado;
    }
        
        public static void mostrar(int[][] matriz) {
        for (int[] fila : matriz) {
            for (int valor : fila) {
                System.out.print(valor);
            }
            System.out.println();
        }
    }
}

