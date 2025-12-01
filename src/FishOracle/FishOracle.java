/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package FishOracle;

import static FishOracle.Fish.nicestFish;


public class FishOracle {

    public static void main(String[] args) {
        
        Fish Amber = new Fish("AngelFish", 5);
        Fish James = new Fish("Guppy", 3);
        
        Fish nice = nicestFish(Amber, James);
        System.out.println("El más amigable es: " + nice.typeOfFish);
    }
}
