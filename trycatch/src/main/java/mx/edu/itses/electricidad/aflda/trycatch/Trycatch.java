/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package mx.edu.itses.electricidad.aflda.trycatch;

/**
 *
 * @author ferlo
 */
public class Trycatch {

    public static void main(String[] args) {
    
        try{
            int a = 10;
            int b = 0;
            int c = a/b;
            System.out.println(c);    
        }catch(ArithmeticException e){
            System.out.println("Error, no se divide entre 0");
        }
    }
}
