/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package EstudianteOracle;

public class Clase {
    
    private String nombre;
    private int puntos;
    private double gpa;
    private int creditos;

    public Clase(String nombre, int creditos, int puntos) {
        this.nombre = nombre;
        this.puntos = puntos;
        this.creditos = creditos;
    }
    
    public void calcularGPA(){
        if(creditos>0){
            this.gpa = (double) puntos/creditos;
        }
    }
    
    public void actualizar(int nuevoCre, int nuevoPun){
        this.creditos += nuevoCre;
        this.puntos += nuevoPun;
        calcularGPA();
    }

    public String getNombre() {
        return nombre;
    }

    public int getPuntos() {
        return puntos;
    }

    public double getGpa() {
        return gpa;
    }

    public int getCreditos() {
        return creditos;
    }
    
    
    
}
