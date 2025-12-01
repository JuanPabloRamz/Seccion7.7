/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ProyectoInventario;

import java.util.InputMismatchException;
import java.util.Scanner;

public class ProductTester {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int maxSize; // (Punto 2.j - Declarar maxSize en main)
        int menuOption; // (Punto 4.a - Variable para la opción del menú)

        // 1. Obtener el número máximo de productos (Punto 2.j)
        maxSize = getNumProducts(scanner);
        Producto[] inventory = new Producto[maxSize];

        // 2. Agregar valores iniciales al inventario (Punto 2.h)
        addToInventory(inventory, scanner);

        // 3. Sistema de Menú (Punto 4)
        do {
            // Obtener la opción del menú del usuario (Punto 4.a)
            menuOption = getMenuOption(scanner);

            // Ejecutar la acción basada en la opción (Punto 4.f)
            if (menuOption != 0) {
                executeMenuChoice(menuOption, inventory, scanner);
            }

        } while (menuOption != 0);

        System.out.println("\n👋 Saliendo del sistema. ¡Adios!");

        // Cerrar el scanner
        scanner.close();
    }

    public static int getNumProducts(Scanner scanner) {
        int maxSize = -1; // (Punto 2.j - Declarar maxSize en getNumProducts)
        boolean valid = false;

        System.out.println("📦 CREACION DE INVENTARIO");
        while (!valid) {
            try {
                System.out.print("Introduzca el numero maximo de productos para el inventario: ");
                maxSize = scanner.nextInt();
                if (maxSize > 0) {
                    valid = true;
                } else {
                    System.err.println("❌ ERROR: El numero de productos debe ser positivo.");
                }
            } catch (InputMismatchException e) {
                System.err.println("❌ ERROR: Entrada no valida. Por favor, introduzca un numero entero.");
                scanner.next(); // Limpiar el buffer
            }
        }
        return maxSize;
    }

    
    public static void addToInventory(Producto[] products, Scanner scanner) {
        int tempNumber;    // (Punto 2.g)
        String tempName;   // (Punto 2.g)
        int tempQty;       // (Punto 2.g)
        double tempPrice;  // (Punto 2.g)

        System.out.println("\n📝 INGRESO DE DATOS DE PRODUCTO");
        for (int i = 0; i < products.length; i++) {
            System.out.println("--- Producto #" + (i + 1) + " ---");
            scanner.nextLine(); // Consumir el salto de línea pendiente

            // Nombre
            System.out.print("Nombre: ");
            tempName = scanner.nextLine();

            // Número de Producto
            tempNumber = -1;
            while (tempNumber <= 0) {
                try {
                    System.out.print("Numero de Producto (entero positivo): ");
                    tempNumber = scanner.nextInt();
                } catch (InputMismatchException e) {
                    System.err.println("❌ ERROR: Numero no valido.");
                } finally {
                    scanner.nextLine(); // Limpiar buffer
                }
            }

            // Cantidad
            tempQty = -1;
            while (tempQty < 0) {
                try {
                    System.out.print("Cantidad en Stock (0 o positivo): ");
                    tempQty = scanner.nextInt();
                } catch (InputMismatchException e) {
                    System.err.println("❌ ERROR: Cantidad no valida.");
                } finally {
                    scanner.nextLine(); // Limpiar buffer
                }
            }

            // Precio
            tempPrice = -1.0;
            while (tempPrice < 0) {
                try {
                    System.out.print("Precio (0.0 o positivo): ");
                    tempPrice = scanner.nextDouble();
                } catch (InputMismatchException e) {
                    System.err.println("❌ ERROR: Precio no valido.");
                } finally {
                    scanner.nextLine(); // Limpiar buffer
                }
            }

            // Crear y agregar el producto a la arreglo
            products[i] = new Producto(tempNumber, tempName, tempQty, tempPrice);
        }
    }

    public static void displayInventory(Producto[] products) {
        System.out.println("\n📋 INVENTARIO ACTUAL");
        if (products.length == 0) {
            System.out.println("El inventario esta vacio.");
        } else {
            for (Producto product : products) {
                System.out.println(product);
            }
        }
    }

    
    public static int getMenuOption(Scanner scanner) {
        int option = -1; // Inicializar para que falle la condición while (Punto 4.a.iii)
        boolean valid = false;

        while (!valid) {
            System.out.println("\n--- MENU DE INVENTARIO ---");
            System.out.println("1. Ver Inventario");
            System.out.println("2. Add al Stock");
            System.out.println("3. Quitar al Stock");
            System.out.println("4. Descontinuar Producto");
            System.out.println("0. Salir");
            System.out.print("Por favor selecciona una opcion: ");

            try {
                option = scanner.nextInt();
                if (option >= 0 && option <= 4) {
                    valid = true;
                } else {
                    System.err.println("❌ ERROR: Opcion fuera de rango. Por favor, introduzca un numero entre 0 y 4.");
                }
            } catch (InputMismatchException e) {
                System.err.println("❌ ERROR: Entrada no valida. Por favor, introduzca un numero entero.");
                scanner.next(); // Limpiar el buffer
            }
        }
        return option;
    }

   
    public static int getProductNumber(Producto[] products, Scanner scanner) {
        int productChoice = -1; // (Punto 4.b.i)
        boolean valid = false;

        System.out.println("\n--- SELECCION DE PRODUCTO ---");
        // Mostrar índice y nombre (Punto 4.b.ii)
        for (int i = 0; i < products.length; i++) {
            System.out.println(i + ". " + products[i].getName());
        }

        while (!valid) {
            try {
                System.out.print("Por favor, introduzca el numero de indice del producto a actualizar (0-" + (products.length - 1) + "): ");
                productChoice = scanner.nextInt();
                // Validar rango (Punto 4.b.iii)
                if (productChoice >= 0 && productChoice < products.length) {
                    valid = true;
                } else {
                    System.err.println("❌ ERROR: Indice fuera de rango. Introduzca un valor entre 0 y " + (products.length - 1) + ".");
                }
            } catch (InputMismatchException e) {
                System.err.println("❌ ERROR: Entrada no valida. Por favor, introduzca un numero entero.");
                scanner.next(); // Limpiar el buffer
            }
        }
        return productChoice;
    }

    
    public static void addInventory(Producto[] products, Scanner scanner) {
        int productChoice;  // (Punto 4.c.i)
        int updateValue = -1; // (Punto 4.c.i)
        boolean valid = false;

        // Obtener la selección del producto (Punto 4.c.ii)
        productChoice = getProductNumber(products, scanner);

        // Obtener el valor de actualización (Punto 4.c.iii)
        while (!valid) {
            try {
                System.out.print("¿Cuantos productos quiere agregar? (0 o positivo): ");
                updateValue = scanner.nextInt();
                if (updateValue >= 0) { // Solo valores positivos o 0
                    valid = true;
                } else {
                    System.err.println("❌ ERROR: El valor a agregar debe ser 0 o un numero positivo.");
                }
            } catch (InputMismatchException e) {
                System.err.println("❌ ERROR: Entrada no valida. Por favor, introduzca un numero entero.");
                scanner.next(); // Limpiar el buffer
            }
        }

        // Actualizar el stock (Punto 4.c.iv)
        products[productChoice].addToInventory(updateValue);
        System.out.println("✅ Stock agregado. Nuevo inventario para " + products[productChoice].getName() + ": " + products[productChoice].getQuantity());
    }

    public static void deductInventory(Producto[] products, Scanner scanner) {
        int productChoice;
        int updateValue = -1;
        boolean valid = false;

        // Obtener la selección del producto
        productChoice = getProductNumber(products, scanner);
        int currentStock = products[productChoice].getQuantity();

        // Obtener el valor de actualización con restricciones (Punto 4.d)
        while (!valid) {
            try {
                System.out.print("¿Cuantos productos quiere restar? (Stock actual: " + currentStock + "): ");
                updateValue = scanner.nextInt();
                if (updateValue >= 0 && updateValue <= currentStock) {
                    valid = true;
                } else if (updateValue < 0) {
                    System.err.println("❌ ERROR: El valor a restar debe ser 0 o un numero positivo.");
                } else { // updateValue > currentStock
                    System.err.println("❌ ERROR: No se puede restar mas de lo que hay en stock. Maximo a restar: " + currentStock);
                }
            } catch (InputMismatchException e) {
                System.err.println("❌ ERROR: Entrada no válida. Por favor, introduzca un número entero.");
                scanner.next(); // Limpiar el buffer
            }
        }

        // Actualizar el stock
        products[productChoice].deductFromInventory(updateValue);
        System.out.println("✅ Stock restado. Nuevo inventario para " + products[productChoice].getName() + ": " + products[productChoice].getQuantity());
    }

    public static void discontinueInventory(Producto[] products, Scanner scanner) {
        int productChoice; // (Punto 4.e.i)

        // Obtener la selección del producto (Punto 4.e.ii)
        productChoice = getProductNumber(products, scanner);

        // Marcar como inactivo (Punto 4.e.iii)
        products[productChoice].setActive(false);
        System.out.println("✅ Producto '" + products[productChoice].getName() + "' ha sido marcado como DESCATALOGADO.");
    }

    
    public static void executeMenuChoice(int menuOption, Producto[] products, Scanner scanner) {
        System.out.println("\n--- EJECUTANDO ACCION ---");
        switch (menuOption) {
            case 1:
                System.out.println("--- Ver Lista de Productos ---");
                displayInventory(products);
                break;
            case 2:
                System.out.println("--- Add al Stock ---");
                addInventory(products, scanner);
                break;
            case 3:
                System.out.println("--- Quitar al Stock ---");
                deductInventory(products, scanner);
                break;
            case 4:
                System.out.println("--- Descontinuar Stock ---");
                discontinueInventory(products, scanner);
                break;
            default:
                // El caso 0 (Exit) ya se maneja en el bucle principal.
                System.err.println("⚠️ Opcion de menu invalida.");
                break;
        }
    }
}
