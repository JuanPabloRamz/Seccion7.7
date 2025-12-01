/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package EstudianteOracle;

public class EstudianteOracle {

    public static void main(String[] args) {
        
        Clase alumno1 = new Clase("Mary Jones", 14, 46);
        Clase alumno2 = new Clase("John Stiner", 60, 173);
        Clase alumno3 = new Clase("Ari Samala", 31, 69);
        
        alumno3.actualizar(13, 52);
        
        System.out.println("El GPA del tercer alumno es: " + alumno3.getGpa());
        System.out.println("Los creditos del tercer alumno es: " + alumno3.getCreditos());
        System.out.println("Los puntos del tercer alumno es: " + alumno3.getPuntos());
    }
}
