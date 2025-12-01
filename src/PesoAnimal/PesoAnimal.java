/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package PesoAnimal;

public class PesoAnimal {

    public static void main(String[] args) {
        
        Clase animal1 = new Clase();
        
        Clase animal2 = new Clase(50, 20, 5);
        
        System.out.println("El primer animal tiene una velocidad de: " + animal1.getSpeed());
        System.out.println("El segundo animal tiene una velocidad de: " + animal2.getSpeed());
    }
}
