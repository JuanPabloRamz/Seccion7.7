/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package FishOracle;

public class Fish {
    
    String typeOfFish;
    int friendliness;

    public Fish() {
        typeOfFish = "Unknown";
        friendliness = 3;
    }

    public Fish(String t, int f) {
        this.typeOfFish = t;
        this.friendliness = f;
    }

    public int getFriendliness() {
        return friendliness;
    }
    
    public static Fish nicestFish(Fish... fishes){
        Fish temp = fishes[0];
        
        for(Fish f : fishes){
            if(f.getFriendliness() > temp.getFriendliness()){
                temp = f;
            }
        }
        return temp;
         }
    
    
    
    
    
}