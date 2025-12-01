/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Vehiculos;

public class Vehicles {

    public static void main(String[] args) {
        
        System.out.println("Manofactura: " + Vehicle.MAKE);
        System.out.println("Vehiculos manufacturados: " + Vehicle.numVehicles);
        
        Vehicle v1 = new Vehicle("Vision");
        Vehicle v2 = new Vehicle("Edict");
                
        System.out.println(v1.toString());
        System.out.println(v2.toString());
        System.out.println("Vehiculos fabricados: " + Vehicle.numVehicles);
        
        v2.setMake("Seer");
        System.out.println(v2.toString());
        
        System.out.println("El motor es: " + Vehicle.Engine.getMAKE());
        System.out.println("Su capacidad es de:  " + Vehicle.Engine.getCapacity());
        
        Vehicle.Engine v3 = new Vehicle.Engine("Fortune");
        
        System.out.println("El vehiculo es un: " + v3.getModel() + "con capacidad de: " + Vehicle.Engine.getCapacity() + " cc");

    }
}
