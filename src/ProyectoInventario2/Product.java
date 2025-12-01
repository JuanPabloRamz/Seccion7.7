/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ProyectoInventario2;

public class Product {
    // Atributos (asumiendo que ya existen getters y setters)
    private int number;
    private String name;
    private int quantity;
    private double price;
    private boolean active;

    // Constructor vacío (si fuera necesario)
    public Product() {
        this.number = 0;
        this.name = "";
        this.quantity = 0;
        this.price = 0.0;
        this.active = true;
    }

    // Constructor principal
    public Product(int number, String name, int quantity, double price) {
        this.number = number;
        this.name = name;
        this.quantity = quantity;
        this.price = price;
        this.active = true; // Por defecto activo
    }

    // --- Getters y Setters ---

    public int getNumber() {
        return number;
    }

    public String getName() {
        return name;
    }

    public int getQuantity() {
        return quantity;
    }

    public double getPrice() {
        return price;
    }

    public boolean isActive() {
        return active;
    }

    // Setter para el estado activo (Punto 4.e.iii)
    public void setActive(boolean active) {
        this.active = active;
    }

    // Setter para la cantidad (si fuera necesario para inicialización)
    public void setQuantity(int quantity) {
        this.quantity = quantity;
    }

    // --- Nuevos métodos de inventario (Punto 3) ---

    /**
     * Suma la cantidad especificada al número de unidades en existencias.
     * @param quantity La cantidad de elementos a sumar.
     */
    public void addToInventory(int quantity) {
        this.quantity += quantity;
    }

    /**
     * Resta la cantidad especificada del número de unidades en existencias.
     * @param quantity La cantidad de elementos a restar.
     */
    public void deductFromInventory(int quantity) {
        this.quantity -= quantity;
    }

    // Método toString para una visualización fácil
    @Override
    public String toString() {
        return String.format("No. Producto: %d | Nombre: %s | Cantidad: %d | Precio: $%.2f | Activo: %b",
            number, name, quantity, price, active);
    }
    
    public double getInventoryValue() {
        return this.quantity * this.price;
    }
    
}
