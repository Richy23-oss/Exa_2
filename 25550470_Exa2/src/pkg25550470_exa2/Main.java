/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */

package pkg25550470_exa2;

import java.util.Scanner;

/**
 *
 * @author invitado
 */
public class Main {

  
    public static boolean esPrimo(int n){
        if (n < 2)return false; 
        for(int i = 2; i <= Math.random()i++){
            if (n % i== 0)return false;
            
        }
    } 
    public static void main(String[] args) {
       Scanner captu = new Scanner (System.in);
       int num;
       int opcion;
        System.out.println("Ingrese un numero enteros: ");
        num = captu.nextInt();
        System.out.println("que desea imprimir?");
        System.out.println("1. Numeros primos ");
        System.out.println("2. Numeros no primos");
        opcion = captu.nextInt();
        
        System.out.println("");
        
        if(opcion ==1) {
            System.out.println("Los numeros primos entre 2 y" + num + "son:");
            for (int i = 2; i <= num; i++){
                if(esPrimo (i)){
                    System.out.print(i + "");
                    for(int j = 0; j<i; j++) System.out.print("*");
                    System.out.println("");
                            
                
            }
            }
        }else if (opcion == 2){
            System.out.println("Los numeros no primos entre 2 y " + num + "son: ");
            for (int i = 2; i <= num; i++){
                if (!esPrimo(i)){
                    System.out.println(i + "");
                    for(int j = 0; j < i; j++)System.out.print("*");
                    System.out.println();
                } 
            }
        }else{
            System.out.println("opcion invalida.");
        
    }
        System.out.print("");
    }
}
