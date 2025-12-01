/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ProyectoInventario2;

public class CD extends Product {
    // Campos de instancia adicionales
    private String artist;
    private int numberOfSongs;
    private String recordLabel;

    // Constructor
    public CD(int number, String name, int quantity, double price, String artist, int numberOfSongs, String recordLabel) {
        super(number, name, quantity, price); // Llamada al constructor de la superclase (Product)
        this.artist = artist;
        this.numberOfSongs = numberOfSongs;
        this.recordLabel = recordLabel;
    }

    // Getters y Setters
    public String getArtist() {
        return artist;
    }

    public void setArtist(String artist) {
        this.artist = artist;
    }

    public int getNumberOfSongs() {
        return numberOfSongs;
    }

    public void setNumberOfSongs(int numberOfSongs) {
        this.numberOfSongs = numberOfSongs;
    }

    public String getRecordLabel() {
        return recordLabel;
    }

    public void setRecordLabel(String recordLabel) {
        this.recordLabel = recordLabel;
    }

    // Sobrescritura del método toString() (Punto 4.b)
    @Override
    public String toString() {
        return String.format(
            "Item Number : %d\n" +
            "Name : %s\n" +
            "Artist : %s\n" +
            "Songs on Album : %d\n" +
            "Record label : %s\n" +
            "Quantity in stock: %d\n" +
            "Price : %.2f\n" +
            "Stock Value : %.1f\n" + // Usar getInventoryValue() de la superclase
            "Product Status : %s",
            getNumber(),
            getName(),
            getArtist(),
            getNumberOfSongs(),
            getRecordLabel(),
            getQuantity(),
            getPrice(),
            getInventoryValue(),
            isActive() ? "Active" : "Discontinued"
        );
    }
}
