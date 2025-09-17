/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.frutasnumericas;

/**
 *
 * @author FATEC ZONA LESTE
*/

import java.util.Scanner;

public class frutasnumericas {
    
    public static void main(String[] args){
        
        Scanner sc1 = new Scanner(System.in);
        System.out.println("Qual fruta é esse número?");
             
                int resposta = sc1.nextInt();
                
                switch(resposta){
                    case 1:
                        System.out.println("Maçã");
                        break;
                    
                    case 2:
                        System.out.println("banana");
                        break;
                     
                    case 3:
                        System.out.println("Larança");
                        break;
                        
                    case 4:
                        System.out.println("Abacaxi");
                        break;
                        
                    case 5:
                        System.out.println("Norango");
                        break;
                    
                    case 6:
                        System.out.println("Limão");
                        break;
                        
                    case 7:
                        System.out.println("Graviola");
                        break;
                    
                    case 8:
                        System.out.println("Manga");
                        break;
                    
                    case 9:
                        System.out.println("Pitaya");
                        break;
                        
                    case 10:
                        System.out.println("Cereja do Café");
                        break;
                   
                        
                    default:
                        System.out.println("Número inválido. Digite outro número.");
                        break;
                }
                sc1.close();
                
    }
    
}
