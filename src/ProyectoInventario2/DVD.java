/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ProyectoInventario2;

public class DVD extends Product {
    
    private int movieLength; 
    private String ageRating; 
    private String filmStudio; 

    // Constructor (Punto 2.b)

    public DVD(int movieLength, String ageRating, int tempQty, double tempPrice, int tempMovieLength, String filmStudio, String tempFilmStudio) {
        this.movieLength = movieLength;
        this.ageRating = ageRating;
        this.filmStudio = filmStudio;
    }
    

    // Getters y Setters (Punto 2.c)
    public int getMovieLength() {
        return movieLength;
    }

    public void setMovieLength(int movieLength) {
        this.movieLength = movieLength;
    }

    public String getAgeRating() {
        return ageRating;
    }

    public void setAgeRating(String ageRating) {
        this.ageRating = ageRating;
    }

    public String getFilmStudio() {
        return filmStudio;
    }

    public void setFilmStudio(String filmStudio) {
        this.filmStudio = filmStudio;
    }

    // Sobrescritura del método de valor de inventario (Punto 3)
    @Override
    public double getInventoryValue() {
        // Obtener valor base de la superclase: quantity * price
        double baseValue = super.getInventoryValue();
        // Sumar una tasa de devolución al almacén del 5%
        double fee = baseValue * 0.05;
        return baseValue + fee;
    }

    // Sobrescritura del método toString() (Punto 4.a)
    @Override
    public String toString() {
        return String.format(
            "Item Number : %d\n" +
            "Name : %s\n" +
            "Movie Length : %d\n" +
            "Age Rating : %s\n" +
            "Film Studio : %s\n" +
            "Quantity in stock: %d\n" +
            "Price : %.2f\n" +
            "Stock Value : %.3f\n" + // Usar getInventoryValue() sobrescrito
            "Product Status : %s",
            getNumber(), // Usar getter para forzar la versión local
            getName(),
            getMovieLength(),
            getAgeRating(),
            getFilmStudio(),
            getQuantity(),
            getPrice(),
            getInventoryValue(),
            isActive() ? "Active" : "Discontinued"
        );
    }
}