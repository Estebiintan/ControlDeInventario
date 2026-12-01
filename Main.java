import java.util.ArrayList;
import java.util.Iterator;

public class Main {
    public static void main(String[] args) {

        // Creamos dos productos
        Producto teclado = new Producto("Teclado", 100.0, 20);
        Producto mouse = new Producto("Mouse", 50.0, 30);

        // Creamos el ArrayList para almacenar los productos
        ArrayList<Producto> inventario = new ArrayList<>();

        // Agregamos los productos al inventario
        inventario.add(teclado);
        inventario.add(mouse);
        inventario.add(new Producto("Monitor", 200.0, 15));
        inventario.add(new Producto("MoUse", 60.0, 10));
        inventario.add(new Producto("MousE", 70.0, 5));

        // Comprobamos si el mouse existe en el inventario usando el método contains() que utiliza equals() para la comparación
        System.out.println(inventario.contains(mouse)); // true
        
        // Comprobamos si existe un producto llamado Celular en el inventario, aunque no lo hayamos agregado, para ver si el método equals() funciona correctamente
        System.out.println(inventario.contains(new Producto("Celular", 1000.0, 5))); // false

        // Comparte la referencia del objeto teclado
        Producto nuevoProducto = teclado; // Intentamos agregar un producto con el mismo nombre que uno existente

        nuevoProducto.cantidad = 50; // Modifica también la cantidad de teclado

        // Evita agregar un producto duplicado (mismo nombre) al inventario
        if (!inventario.contains(nuevoProducto)) {
            System.out.println("Producto agregado");
            inventario.add(nuevoProducto);
        } else {
            // Si ya existe, evitamos agregar un duplicado
            System.out.println("El producto ya existe en el inventario. No se agregará un duplicado.");
        }


        // Mostramos la cantidad de productos en el inventario después de intentar agregar un duplicado
        System.out.println("Total de productos: " + inventario.size());

        // Comprobamos que la modificación de nuevoProducto
        // también afectó al objeto teclado porque comparten la misma referencia
        System.out.println("Cantidad de teclados: " + teclado.cantidad); // 50

        
        // Aquí implementaremos la eliminación con Iterator
        Iterator<Producto> iterator = inventario.iterator();
        
        // Recorremos el inventario y eliminamos el producto "Mouse" si existe
        while (iterator.hasNext()) {

            // Obtenemos el siguiente producto en el inventario
            Producto producto = iterator.next();

            // Comprobamos si el nombre del producto es "Mouse" (ignorando mayúsculas y minúsculas)
            if (producto.nombre.equalsIgnoreCase("Mouse")) {

                // Eliminamos el producto "Mouse" del inventario
                iterator.remove(); 

                // Imprimimos un mensaje indicando que el producto ha sido eliminado
                System.out.println("Producto eliminado:" + producto.nombre);
            }
        }

        // Mostramos la cantidad de productos 
            System.out.println("\nProductos restantes:");

        // Recorremos el inventario y mostramos los productos restantes
        for (Producto producto : inventario) {
            System.out.println(producto.nombre);

        }
    
        System.out.println("Total de productos: " + inventario.size());
    }

}