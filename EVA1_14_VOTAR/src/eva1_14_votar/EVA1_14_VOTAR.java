/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package eva1_14_votar;

import java.util.Scanner;

/**
 *
 * @author acer
 */
public class EVA1_14_VOTAR {

    
    public static void main(String[] args) {
          
    double EDAD;
    Scanner captu = new Scanner(System.in);
    System.out.println("Introduce tu EDAD:");
    EDAD = captu.nextDouble();
    if (EDAD >= 18){
        System.out.println(" PUEDES VOTAR;");}
    if (EDAD < 18){
        System.out.println(" NO PUEDES VOTAR");
    }
    
    }
    
}
