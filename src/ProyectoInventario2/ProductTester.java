/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ProyectoInventario2;

import java.util.InputMismatchException;
import java.util.Scanner;
import java.util.InputMismatchException;
import java.util.Scanner;

public class ProductTester {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int max_size; 
        int opcion_menu; 
        
        // 1. Obtener el numero maximo de productos
        max_size = obtenerNumProductos(scanner);
        Product[] inventario = new Product[max_size];

        // 2. Agregar valores iniciales al inventario 
        agregarAInventario(inventario, scanner);

        // 3. Sistema de Menu 
        do {
            // Obtener la opcion del menu del usuario 
            opcion_menu = obtenerOpcionMenu(scanner);

            // Ejecutar la accion basada en la opcion 
            if (opcion_menu != 0) {
                ejecutarOpcionMenu(opcion_menu, inventario, scanner);
            }

        } while (opcion_menu != 0);

        System.out.println("\n👋 Saliendo del sistema. ¡Adios!");

        // Cerrar el scanner
        scanner.close();
    }

    // --- Metodos de Refactorizacion Inicial ---

    /**
     * Obtiene el numero maximo de productos del usuario.
     */
    public static int obtenerNumProductos(Scanner scanner) {
        int max_size = -1;
        boolean valido = false;

        System.out.println("📦 CREACION DE INVENTARIO");
        while (!valido) {
            try {
                System.out.print("Introduzca el numero maximo de productos para el inventario: ");
                max_size = scanner.nextInt();
                if (max_size > 0) {
                    valido = true;
                } else {
                    System.err.println("❌ ERROR: El numero de productos debe ser positivo.");
                }
            } catch (InputMismatchException e) {
                System.err.println("❌ ERROR: Entrada no valida. Por favor, introduzca un numero entero.");
                scanner.next(); // Limpiar el buffer
            }
        }
        return max_size;
    }

    /**
     * Permite al usuario añadir productos (CD o DVD) a la arreglo.
     * Este metodo coordina la eleccion del tipo de producto.
     */
    public static void agregarAInventario(Product[] productos, Scanner scanner) {
        int eleccion_stock = -1; 

        System.out.println("\n📝 INGRESO DE DATOS DE PRODUCTO");
        for (int i = 0; i < productos.length; i++) {
            System.out.println("--- Ingresando Producto #" + (i + 1) + " (Posicion de array: " + i + ") ---");
            boolean eleccion_valida = false;

            // Bucle de eleccion de producto
            while (!eleccion_valida) {
                System.out.println("1: CD");
                System.out.println("2: DVD");
                System.out.print("Por favor ingrese el tipo de producto: ");

                try {
                    eleccion_stock = scanner.nextInt();
                    if (eleccion_stock == 1 || eleccion_stock == 2) {
                        eleccion_valida = true;
                    } else {
                        System.err.println("❌ ERROR: ¡Solo se permiten los numeros 1 o 2!");
                    }
                } catch (InputMismatchException e) {
                    System.err.println("❌ ERROR: Entrada no valida. Por favor, introduzca un numero entero.");
                    scanner.next(); // Limpiar el buffer
                }
            }

            // Condicion para llamar al metodo de adicion adecuado
            if (eleccion_stock == 1) {
                agregarCDAInventario(productos, scanner, i);
            } else if (eleccion_stock == 2) {
                agregarDVDAInventario(productos, scanner, i);
            }
        }
    }
    
    /**
     * Agrega un objeto CD a la arreglo de productos.
     */
    public static void agregarCDAInventario(Product[] productos, Scanner scanner, int i) {
        // Variables temporales
        String temp_nombre;
        String temp_artista;
        String temp_discografica;
        int temp_num_canciones;
        int temp_cantidad;
        double temp_precio;
        int temp_numero;

        scanner.nextLine(); // Limpiar el buffer de entrada

        // Solicitudes en el orden correcto
        System.out.print("Por favor ingrese el nombre del CD: ");
        temp_nombre = scanner.nextLine();

        System.out.print("Por favor ingrese el nombre del artista: ");
        temp_artista = scanner.nextLine();

        System.out.print("Por favor ingrese el nombre de la discografica: ");
        temp_discografica = scanner.nextLine();

        // Obtener Numero de Canciones
        temp_num_canciones = -1;
        while (temp_num_canciones < 0) {
            try {
                System.out.print("Por favor ingrese el numero de canciones: ");
                temp_num_canciones = scanner.nextInt();
            } catch (InputMismatchException e) {
                System.err.println("❌ ERROR: Entrada no valida para el numero de canciones.");
            } finally {
                scanner.nextLine(); // Limpiar buffer
            }
        }

        // Obtener Cantidad
        temp_cantidad = -1;
        while (temp_cantidad < 0) {
            try {
                System.out.print("Por favor ingrese la cantidad en stock para este producto: ");
                temp_cantidad = scanner.nextInt();
            } catch (InputMismatchException e) {
                System.err.println("❌ ERROR: Entrada no valida para la cantidad.");
            } finally {
                scanner.nextLine(); // Limpiar buffer
            }
        }

        // Obtener Precio
        temp_precio = -1.0;
        while (temp_precio < 0) {
            try {
                System.out.print("Por favor ingrese el precio para este producto: ");
                temp_precio = scanner.nextDouble();
            } catch (InputMismatchException e) {
                System.err.println("❌ ERROR: Entrada no valida para el precio.");
            } finally {
                scanner.nextLine(); // Limpiar buffer
            }
        }

        // Obtener Numero de Articulo
        temp_numero = -1;
        while (temp_numero <= 0) {
            try {
                System.out.print("Por favor ingrese el numero de articulo: ");
                temp_numero = scanner.nextInt();
            } catch (InputMismatchException e) {
                System.err.println("❌ ERROR: Entrada no valida para el numero de articulo.");
            } finally {
                scanner.nextLine(); // Limpiar buffer
            }
        }

        // Crear y agregar el objeto CD 
        productos[i] = new CD(temp_numero, temp_nombre, temp_cantidad, temp_precio, temp_artista, temp_num_canciones, temp_discografica);
        System.out.println("✅ CD agregado con exito en la posicion " + i + ".");
    }
    
    /**
     * Agrega un objeto DVD a la arreglo de productos.
     */
    public static void agregarDVDAInventario(Product[] productos, Scanner scanner, int i) {
        // Variables temporales
        String temp_nombre;
        String temp_estudio;
        String temp_clasificacion_edad;
        int temp_duracion_minutos;
        int temp_cantidad;
        double temp_precio;
        int temp_numero;

        scanner.nextLine(); // Limpiar el buffer de entrada

        // Solicitudes en el orden correcto
        System.out.print("Por favor ingrese el nombre del DVD: ");
        temp_nombre = scanner.nextLine();

        System.out.print("Por favor ingrese el nombre del estudio cinematografico: ");
        temp_estudio = scanner.nextLine();

        System.out.print("Por favor ingrese la clasificacion de edad: ");
        temp_clasificacion_edad = scanner.nextLine();

        // Obtener Duracion en Minutos
        temp_duracion_minutos = -1;
        while (temp_duracion_minutos < 0) {
            try {
                System.out.print("Por favor ingrese la duracion en minutos: ");
                temp_duracion_minutos = scanner.nextInt();
            } catch (InputMismatchException e) {
                System.err.println("❌ ERROR: Entrada no valida para la duracion.");
            } finally {
                scanner.nextLine(); // Limpiar buffer
            }
        }

        // Obtener Cantidad
        temp_cantidad = -1;
        while (temp_cantidad < 0) {
            try {
                System.out.print("Por favor ingrese la cantidad en stock para este producto: ");
                temp_cantidad = scanner.nextInt();
            } catch (InputMismatchException e) {
                System.err.println("❌ ERROR: Entrada no valida para la cantidad.");
            } finally {
                scanner.nextLine(); // Limpiar buffer
            }
        }

        // Obtener Precio
        temp_precio = -1.0;
        while (temp_precio < 0) {
            try {
                System.out.print("Por favor ingrese el precio para este producto: ");
                temp_precio = scanner.nextDouble();
            } catch (InputMismatchException e) {
                System.err.println("❌ ERROR: Entrada no valida para el precio.");
            } finally {
                scanner.nextLine(); // Limpiar buffer
            }
        }

        // Obtener Numero de Articulo
        temp_numero = -1;
        while (temp_numero <= 0) {
            try {
                System.out.print("Por favor ingrese el numero de articulo: ");
                temp_numero = scanner.nextInt();
            } catch (InputMismatchException e) {
                System.err.println("❌ ERROR: Entrada no valida para el numero de articulo.");
            } finally {
                scanner.nextLine(); // Limpiar buffer
            }
        }

        // Crear y agregar el objeto DVD 
        productos[i] = new DVD(temp_numero, temp_nombre, temp_cantidad, temp_precio, temp_duracion_minutos, temp_clasificacion_edad, temp_estudio);
        System.out.println("✅ DVD agregado con exito en la posicion " + i + ".");
    }


    /**
     * Muestra el inventario completo.
     */
    public static void mostrarInventario(Product[] productos) {
        System.out.println("\n📋 INVENTARIO ACTUAL");
        if (productos.length == 0) {
            System.out.println("El inventario esta vacio.");
        } else {
            for (Product producto : productos) {
                System.out.println("---");
                System.out.println(producto); // Llama a toString() de la subclase
            }
            System.out.println("---");
        }
    }

    // --- Metodos de Sistema de Menus ---

    /**
     * Muestra las opciones del menu y devuelve la eleccion del usuario.
     */
    public static int obtenerOpcionMenu(Scanner scanner) {
        int opcion = -1; 
        boolean valido = false;

        while (!valido) {
            System.out.println("\n--- MENU DE INVENTARIO ---");
            System.out.println("1. Ver Inventario");
            System.out.println("2. Agregar Stock");
            System.out.println("3. Deducir Stock");
            System.out.println("4. Descatalogar Producto");
            System.out.println("0. Salir");
            System.out.print("Por favor ingrese una opcion de menu: ");

            try {
                opcion = scanner.nextInt();
                if (opcion >= 0 && opcion <= 4) {
                    valido = true;
                } else {
                    System.err.println("❌ ERROR: Opcion fuera de rango. Por favor, introduzca un numero entre 0 y 4.");
                }
            } catch (InputMismatchException e) {
                System.err.println("❌ ERROR: Entrada no valida. Por favor, introduzca un numero entero.");
                scanner.next(); // Limpiar el buffer
            }
        }
        return opcion;
    }

    /**
     * Muestra la lista de productos y permite al usuario seleccionar uno por indice.
     */
    public static int obtenerNumeroProducto(Product[] productos, Scanner scanner) {
        int eleccion_producto = -1; 
        boolean valido = false;

        System.out.println("\n--- SELECCION DE PRODUCTO ---");
        // Mostrar indice y nombre
        for (int i = 0; i < productos.length; i++) {
            System.out.println(i + ". " + productos[i].getName());
        }

        while (!valido) {
            try {
                System.out.print("Por favor, introduzca el numero de indice del producto a actualizar (0-" + (productos.length - 1) + "): ");
                eleccion_producto = scanner.nextInt();
                // Validar rango 
                if (eleccion_producto >= 0 && eleccion_producto < productos.length) {
                    valido = true;
                } else {
                    System.err.println("❌ ERROR: Indice fuera de rango. Introduzca un valor entre 0 y " + (productos.length - 1) + ".");
                }
            } catch (InputMismatchException e) {
                System.err.println("❌ ERROR: Entrada no valida. Por favor, introduzca un numero entero.");
                scanner.next(); // Limpiar el buffer
            }
        }
        return eleccion_producto;
    }

    /**
     * Agrega unidades al stock de un producto seleccionado.
     */
    public static void agregarStock(Product[] productos, Scanner scanner) {
        int eleccion_producto; 
        int valor_actualizacion = -1; 
        boolean valido = false;

        // Obtener la seleccion del producto 
        eleccion_producto = obtenerNumeroProducto(productos, scanner);

        // Obtener el valor de actualizacion 
        while (!valido) {
            try {
                System.out.print("¿Cuantos productos quiere agregar? (0 o positivo): ");
                valor_actualizacion = scanner.nextInt();
                if (valor_actualizacion >= 0) { // Solo valores positivos o 0
                    valido = true;
                } else {
                    System.err.println("❌ ERROR: El valor a agregar debe ser 0 o un numero positivo.");
                }
            } catch (InputMismatchException e) {
                System.err.println("❌ ERROR: Entrada no valida. Por favor, introduzca un numero entero.");
                scanner.next(); // Limpiar el buffer
            }
        }

        // Actualizar el stock 
        productos[eleccion_producto].addToInventory(valor_actualizacion);
        System.out.println("✅ Stock agregado. Nuevo inventario para " + productos[eleccion_producto].getName() + ": " + productos[eleccion_producto].getQuantity());
    }

    /**
     * Resta unidades del stock de un producto seleccionado.
     */
    public static void deducirStock(Product[] productos, Scanner scanner) {
        int eleccion_producto;
        int valor_actualizacion = -1;
        boolean valido = false;

        // Obtener la seleccion del producto
        eleccion_producto = obtenerNumeroProducto(productos, scanner);
        int stock_actual = productos[eleccion_producto].getQuantity();

        // Obtener el valor de actualizacion con restricciones 
        while (!valido) {
            try {
                System.out.print("¿Cuantos productos quiere restar? (Stock actual: " + stock_actual + "): ");
                valor_actualizacion = scanner.nextInt();
                if (valor_actualizacion >= 0 && valor_actualizacion <= stock_actual) {
                    valido = true;
                } else if (valor_actualizacion < 0) {
                    System.err.println("❌ ERROR: El valor a restar debe ser 0 o un numero positivo.");
                } else { // valor_actualizacion > stock_actual
                    System.err.println("❌ ERROR: No se puede restar mas de lo que hay en stock. Maximo a restar: " + stock_actual);
                }
            } catch (InputMismatchException e) {
                System.err.println("❌ ERROR: Entrada no valida. Por favor, introduzca un numero entero.");
                scanner.next(); // Limpiar el buffer
            }
        }

        // Actualizar el stock
        productos[eleccion_producto].deductFromInventory(valor_actualizacion);
        System.out.println("✅ Stock restado. Nuevo inventario para " + productos[eleccion_producto].getName() + ": " + productos[eleccion_producto].getQuantity());
    }

    /**
     * Marca un producto seleccionado como descatalogado (inactivo).
     */
    public static void descatalogarProducto(Product[] productos, Scanner scanner) {
        int eleccion_producto; 

        // Obtener la seleccion del producto 
        eleccion_producto = obtenerNumeroProducto(productos, scanner);

        // Marcar como inactivo 
        productos[eleccion_producto].setActive(false);
        System.out.println("✅ Producto '" + productos[eleccion_producto].getName() + "' ha sido marcado como DESCATALOGADO.");
    }

    /**
     * Ejecuta el metodo apropiado basado en la opcion del menu.
     */
    public static void ejecutarOpcionMenu(int opcion_menu, Product[] productos, Scanner scanner) {
        System.out.println("\n--- EJECUTANDO ACCION ---");
        switch (opcion_menu) {
            case 1:
                System.out.println("--- Ver Lista de Productos ---");
                mostrarInventario(productos);
                break;
            case 2:
                System.out.println("--- Agregar Stock ---");
                agregarStock(productos, scanner);
                break;
            case 3:
                System.out.println("--- Deducir Stock ---");
                deducirStock(productos, scanner);
                break;
            case 4:
                System.out.println("--- Descatalogar Stock ---");
                descatalogarProducto(productos, scanner);
                break;
            default:
                // El caso 0 (Salir) ya se maneja en el bucle principal.
                System.err.println("⚠️ Opcion de menu invalida.");
                break;
        }
    }
}
