import java.util.HashMap;
import java.util.Map;

public class Main {
    public static void main(String[] args) {

        // Creamos dos productos
        Producto teclado = new Producto("Teclado", 100.0, 20);
        Producto mouse = new Producto("Mouse", 50.0, 30);
        // Creamos un nuevo producto con el mismo nombre que el mouse pero con diferente precio y cantidad
        Producto nuevoMouse = new Producto("Mouse", 60.0, 50);

        // Creamos un HashMap para almacenar los productos con su nombre como clave
        HashMap<String, Producto> inventarioMap = new HashMap<>();

    
        inventarioMap.put("Teclado", teclado);
        inventarioMap.put("Mouse", mouse);

        // Intentamos agregar el nuevoMouse al inventario, pero solo si no existe un producto con el mismo nombre
        inventarioMap.putIfAbsent("Mouse", nuevoMouse);

        Producto monitor = new Producto("Monitor", 200.0, 15);

        Producto productoEncontrado = inventarioMap.get("Mouse");
        
        // Reemplazamos el producto "Mouse" con el nuevoMouse
        inventarioMap.replace("Mouse", nuevoMouse);

        

        if (productoEncontrado != null) {

        productoEncontrado.cantidad += 5;
        System.out.println("Nueva Cantidad: " + productoEncontrado.cantidad);

        } else {

        System.out.println("El producto no existe");

    }
        if (!inventarioMap.containsKey(monitor.nombre)) {

            inventarioMap.put(monitor.nombre, monitor);
            System.out.println("Producto registrado correctamente");
            // Eliminamos el producto "Monitor" del inventario
            inventarioMap.remove("Monitor", monitor);
        } else {
            System.out.println("El producto ya existe");

        }

        System.out.println("---- INVENTARIO ENTRYSET ----");
        for (Map.Entry<String, Producto> entrada : inventarioMap.entrySet()) {
            String nombreProducto = entrada.getKey();
            double precioProducto = entrada.getValue().precio;
            int cantidadProducto = entrada.getValue().cantidad;
            System.out.println("Producto: " + nombreProducto);
            System.out.println("Precio: " + precioProducto);
            System.out.println("Cantidad: " + cantidadProducto);
        }


        System.out.println("---- INVENTARIO FOR EACH ----");
        for (Producto producto : inventarioMap.values()) {
            System.out.println("Producto: " + producto.nombre);
            System.out.println("Precio: " + producto.precio);
            System.out.println("Cantidad: " + producto.cantidad);
        }

        System.out.println("---- INVENTARIO ForEach ----");
        inventarioMap.forEach((nombreProducto, producto) -> {
            System.out.println("Producto: " + nombreProducto);
            System.out.println("Precio: " + producto.precio);
            System.out.println("Cantidad: " + producto.cantidad);
        });
    }

}

