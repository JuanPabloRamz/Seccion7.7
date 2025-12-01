/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package PesoAnimal;

public class Clase {
    
    int height, weight;
    double speed;

    public Clase() {
        this.height = 50;
        this.weight = 4;
        this.speed = 2;
        
    }

    public Clase(int h, int w, double s) {
        this.height = h;
        this.weight = w;
        this.speed = s;
    }
    
    public double getTime(double miles) { //o y triangulo  //gets the number of hours to go these miles 
   return miles/speed; 
  } 
    
  public int getWeight() { //o
   return weight; 
  } 
  
  public int getHeight() { //o
   return height; 
  } 
  
  public double getSpeed() { //o
   return speed; 
  }
    
}
