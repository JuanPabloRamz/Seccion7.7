/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Vehiculos;

public class Vehicle {
    
    public static String MAKE = "Augur";
    public static int numVehicles = 0;
    
    private String chassisNo;
    private String model;

    public Vehicle(String model) {
        numVehicles ++;
        this.chassisNo = "ch" + numVehicles;
        this.model = model;
        
        System.out.println("Vehicle manufactured");
    }

    public String getChassisNo() {
        return chassisNo;
    }

    public void setChassisNo(String chassisNo) {
        this.chassisNo = chassisNo;
    }

    public String getModel() {
        return model;
    }

    public void setModel(String model) {
        this.model = model;
    }
    
    public void setMake(String NewMake){
        MAKE = NewMake;
    }

    @Override
    public String toString() {
        return "Vehicle{" + "is manufactured by: " + MAKE + "chassis Number =" + chassisNo + ", model =" + model + '}';
    }

    
    public static class Engine extends Vehicle{
        
        public Engine(String model){
            super(model);
        }
        
        private static final String MAKE = "Predicter";
        private static final int capacity = 1600;

        public static String getMAKE() {
            return MAKE;
        }

        public static int getCapacity() {
            return capacity;
        }
        
        
    }
    
    
    
}
