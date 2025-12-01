/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package lascartas;

import java.util.Scanner;

public class LasCartas {

    public static void main(String[] args) {
        
        Scanner sc = new Scanner(System.in);
        
        int puntos = 0;
        int cartas = 0;
        
        for (int i = 0; i < 2; i++) {
            int suit = (int)(Math.random()*4+1);
            int face = (int)(Math.random()*13+1);
            
            Tarjetas c = new Tarjetas(suit, face);
            
            System.out.println(c);
            puntos += c.points;
            cartas++;
        }
        
        System.out.println("Puntos en total: " + puntos);
        
        while(puntos < 21 && cartas < 5){
            System.out.println("¿Quieres otra carta? (si/no): ");
            String res = sc.nextLine();
            
            if(res == "si"){
            int suit = (int)(Math.random()*4+1);
            int face = (int)(Math.random()*13+1);
            
            Tarjetas cc = new Tarjetas(suit, face);
            
            System.out.println(cc);
            puntos += cc.points;
            cartas++;   
            
                System.out.println("Total actualizado: " + puntos);
            }else if(res == "no"){
                break;
            }
            
            
        }
        
        System.out.println("Cartas tomadas: " + cartas);
        System.out.println("Puntaje final: " + puntos);
        
        if(puntos == 21){
            System.out.println("Ganaste");
        }else if (puntos > 21){
            System.out.println("Pasaste de 21, perdiste");
        }
    }
}
