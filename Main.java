import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

public class Main {
    public static void main(String[] args) {

        // Creamos dos productos
        Producto teclado = new Producto("Teclado", 100.0, 20);
        Producto mouse = new Producto("Mouse", 50.0, 30);

        // Creamos un HashMap para almacenar los productos con su nombre como clave
        HashMap<String, Producto> inventarioMap = new HashMap<>();

        // inventarioMap.put(teclado.nombre, teclado);
        inventarioMap.put("Teclado", teclado);
        inventarioMap.put("Mouse", mouse);

        // imprimimos el inventario inicial
        System.out.println("Inventario inicial:");
        // Recorremos el HashMap y mostramos los productos almacenados
        for (String key : inventarioMap.keySet()) {
            // Obtenemos el producto correspondiente a la clave actual
            Producto producto = inventarioMap.get(key);
            // imprimimos los detalles del producto
            System.out.println("Nombre: " + producto.nombre + ", Precio: " + producto.precio + ", Cantidad: " + producto.cantidad);
        }

        // Buscamos un producto en el inventario usando su nombre como clave
        Producto productoBuscado = inventarioMap.get("Mouse");
        // Comprobamos si el producto buscado existe en el inventario
        if (productoBuscado != null) {
            System.out.println("\nProducto buscado:");
            System.out.println("Nombre: " + productoBuscado.nombre + ", Precio: " + productoBuscado.precio + ", Cantidad: " + productoBuscado.cantidad);
            
            productoBuscado.cantidad += 10; // Incrementamos la cantidad del producto buscado
            System.out.println("Cantidad actualizada del producto 'Mouse': " + productoBuscado.cantidad);



        } else {
            System.out.println("\nProducto no encontrado.");

        }

        Producto productoTeclado = inventarioMap.get("Teclado");

        if (inventarioMap.containsKey("Teclado")) {
            System.out.println("\nProducto buscado:");
            System.out.println("Producto eliminado: " + productoTeclado.nombre + ", Precio: " + productoTeclado.precio + ", Cantidad: " + productoTeclado.cantidad);
            inventarioMap.remove("Teclado");
            System.out.println(inventarioMap.size());
        } else {
            System.out.println("\nProducto no encontrado.");
        }

        if (inventarioMap.containsKey("Mouse")) {
            System.out.println("\nEl producto 'Mouse' existe en el inventario.");
        } else {
            System.out.println("\nEl producto 'Mouse' no existe en el inventario.");
            inventarioMap.put("Mouse", new Producto("Mouse", 50.0, 30));
        }

        for (Map.Entry<String, Producto> entry : inventarioMap.entrySet()) {
            String key = entry.getKey();
            Producto producto = entry.getValue();
            System.out.println("Clave: " + key + ", Nombre: " + producto.nombre + ", Precio: " + producto.precio + ", Cantidad: " + producto.cantidad);
        }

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