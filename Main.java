import java.util.ArrayList;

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

        //Declaramos el nombre del producto que queremos buscar
        String nombreProducto = "Mouse";

        // Creamos la referencia inicialmente nula
        Producto productoEncontrado = null;

        // Recorremos el inventario para buscar el producto por nombre
        for(Producto producto : inventario) {

            // Comparamos los nombre ignorando mayúsculas y minúsculas
            if(producto.nombre.equalsIgnoreCase(nombreProducto)) {

                // Guardamos la referencia del producto encontrado
                productoEncontrado = producto;

                // Detenemos la búsqueda
                break;
            }
        }
        // Podemos usar el productoEncontrado para eliminarlo del inventario si se encuentra
    if (productoEncontrado != null) {

        // Mostramos la información del producto encontrado
        System.out.println("Producto encontrado: " + productoEncontrado.nombre + ", Precio: " + productoEncontrado.precio + ", Cantidad: " + productoEncontrado.cantidad);
            
            inventario.remove(productoEncontrado); // Eliminamos el producto encontrado del inventario

            //imprimimos un mensaje indicando que el producto ha sido eliminado
            System.out.println("Producto eliminado del inventario: " + productoEncontrado.nombre);

            // Mostramos la cantidad de productos en el inventario después de eliminar el producto
            System.out.println("Total de productos: " + inventario.size());

            // Mostramos los productos restantes en el inventario
            System.out.println("\nProductos restantes en el inventario:");
            
            // Recorremos el inventario y mostramos los nombres de los productos restantes
            for (Producto producto : inventario) {
                System.out.println("Nombre: " + producto.nombre);
            }

    } else {
        // Si no se encuentra el producto, mostramos un mensaje indicando que no se encontró
        System.out.println("Producto no encontrado");
        }
         
    }

}