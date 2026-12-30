import java.util.HashMap;
import java.util.HashSet;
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

        HashSet<Producto> inventarioSet = new HashSet<>();
    
        inventarioSet.add(teclado);
        inventarioSet.add(mouse);
        inventarioSet.add(teclado);

        inventarioSet.add(nuevoMouse);

        inventarioMap.put("Teclado", teclado);
        inventarioMap.put("Mouse", mouse);

        System.out.println("Productos en HashSet: " + inventarioSet.size());
        System.out.println("Productos en HashMap: " + inventarioMap.size());



        System.out.println("---- INVENTARIO HASHSET ----");
        for (Producto producto : inventarioSet) {
            System.out.println("Producto: " + producto.nombre);
            System.out.println("Precio: " + producto.precio);
            System.out.println("Cantidad " + producto.cantidad);
        }

        // Intentamos agregar el nuevoMouse al inventario, pero solo si no existe un producto con el mismo nombre
        inventarioMap.putIfAbsent("Mouse", nuevoMouse);
        inventarioSet.add(nuevoMouse);

        Producto celular = new Producto("Celular", 300.0, 10);
        registrarProducto(inventarioMap, inventarioSet, celular);
        Producto monitor = new Producto("Monitor", 200.0, 15);
        actualizarProducto(inventarioMap, inventarioSet, "Teclado", 120.0, 35);
        actualizarStock(inventarioMap, "Mouse", 45);
        actualizarStock(inventarioMap, "Tablet", 20);
        actualizarStock(inventarioMap, "Mouse", -5);
        Producto productoActualizado = buscarProducto(inventarioMap, "Teclado");
        registrarEntrada(inventarioMap, "Mouse", 15);
        registrarSalida(inventarioMap, "Mouse", -1);
        

        Producto mouseActualizado = buscarProducto(inventarioMap, "Mouse");

        System.out.println("Stock actual de Mouse: " + mouseActualizado.cantidad);


        if (productoActualizado != null) {
            System.out.println("Producto encontrado: " + productoActualizado.nombre);
            System.out.println("Precio: " + productoActualizado.precio);
            System.out.println("Cantidad: " + productoActualizado.cantidad);
        } else {
            System.out.println("El producto Teclado no existe en el inventario.");
        }
        Producto productoEncontrado = buscarProducto(inventarioMap, "Mouse");
        Producto productoTablet = buscarProducto(inventarioMap, "Tablet");

        if (productoTablet != null) {
            System.out.println("Producto encontrado: " + productoTablet.nombre);
            System.out.println("Precio: " + productoTablet.precio);
            System.out.println("Cantidad: " + productoTablet.cantidad);
        } else {
            System.out.println("El producto Tablet no existe");
        }

        if (productoEncontrado != null) {

        int cantidadProducto = productoEncontrado.cantidad;
        String nombreProducto = productoEncontrado.nombre;
        double precioProducto = productoEncontrado.precio;

        System.out.println("Producto encontrado: " + nombreProducto);
        System.out.println("Precio: " + precioProducto);
        System.out.println("Cantidad: " + cantidadProducto);

        } else {

        System.out.println("El producto no existe");

    }
        if (inventarioSet.add(monitor)) {

            inventarioMap.put("Monitor", monitor);

            System.out.println("Producto registrado correctamente");
        
        } else {
            System.out.println("El producto ya existe");

        }

        mostrarProductosBajoStock(inventarioMap, 25);
        System.out.println("Valor total del inventario: " + calcularValorInventario(inventarioMap));

        System.out.println("---- INVENTARIO ENTRYSET ----");
        for (Map.Entry<String, Producto> entrada : inventarioMap.entrySet()) {
            if (entrada.getValue().cantidad <= 25) {
                String nombreProducto = entrada.getKey();
                double precioProducto = entrada.getValue().precio;
                int cantidadProducto = entrada.getValue().cantidad;
                System.out.println("Producto: " + nombreProducto);
                System.out.println("Precio: " + precioProducto);
                System.out.println("Cantidad: " + cantidadProducto);
            } else{
                    System.out.println("El producto " + entrada.getKey() + " tiene suficiente stock.");
                }
            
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

     eliminarProducto(inventarioMap, inventarioSet, "Mouse");
        System.out.println("HashMap final: " + inventarioMap.size());
        System.out.println("HashSet final: " + inventarioSet.size());
       
    }
      public static void eliminarProducto(HashMap<String, Producto> inventarioMap, HashSet<Producto> inventarioSet, String nombreProducto) {
            
        Producto productoEncontrado = inventarioMap.get(nombreProducto);

            if (productoEncontrado != null) {

                inventarioMap.remove(nombreProducto);
                inventarioSet.remove(productoEncontrado);

                System.out.println("Producto eliminado: " + nombreProducto);
            } else {
                System.out.println("El producto " + nombreProducto + " no existe en el inventario.");
            }
        }
        
        public static boolean registrarProducto(HashMap<String, Producto> inventarioMap, HashSet<Producto> inventarioSet, Producto producto) {
    
            
            if (inventarioSet == null || inventarioMap == null) {
                System.out.println("El inventario no está inicializado.");
                return false;
            }

            if (producto == null) {
                System.out.println("No se puede registrar un producto null.");
                return false;
            }   

            if (inventarioMap.containsKey(producto.nombre)) {
                System.out.println("El producto " + producto.nombre + " ya existe en el inventario.");
                return false;
            }

            if (inventarioSet.add(producto)) {

                inventarioMap.put(producto.nombre, producto);
                System.out.println("Producto registrado correctamente: " + producto.nombre);
                return true;
            } else {
                System.out.println("El producto " + producto.nombre + " ya existe en el inventario.");
                return false;
            }
     }

     public static Producto buscarProducto(HashMap<String, Producto> inventarioMap, String nombreProducto) {

        if (inventarioMap == null) {
            return null;
        }

        if (nombreProducto == null || nombreProducto.isEmpty()) {
            return null;
        }

        Producto productoEncontrado = inventarioMap.get(nombreProducto);
        
        return productoEncontrado;
        
}

     public static boolean actualizarProducto(HashMap<String, Producto> inventarioMap, HashSet<Producto> inventarioSet, String nombreProducto, double nuevoPrecio, int nuevaCantidad) { 
        
        if (inventarioMap == null || inventarioSet == null) {
            System.out.println("El inventario no está inicializado.");
            return false;
        }

        if (nombreProducto == null || nombreProducto.isEmpty()) {
            System.out.println("El nombre del producto no puede ser nulo o vacío.");
            return false;
        }

        if (!inventarioMap.containsKey(nombreProducto)) {
            System.out.println("El producto " + nombreProducto + " no existe en el inventario.");
            return false;
        }

        Producto productoExistente = inventarioMap.get(nombreProducto);


        if (nuevoPrecio >= 0 && nuevaCantidad >= 0) {
            productoExistente.precio = nuevoPrecio;
            productoExistente.cantidad = nuevaCantidad;
            System.out.println("Producto actualizado correctamente: " + nombreProducto);
            return true;
        } else {
            System.out.println("El precio y la cantidad deben ser mayores o iguales a cero.");
            return false;
        }
        
        
        
     }

     public static void actualizarStock(HashMap<String, Producto> inventarioMap, String nombreProducto, int nuevaCantidad) {

        if (inventarioMap == null) {
            System.out.println("El inventario no está inicializado.");
            return;
        }
        if (nombreProducto == null || nombreProducto.isEmpty()) {
            System.out.println("El nombre del producto no puede ser nulo o vacío.");
            return;
        }

        if (!inventarioMap.containsKey(nombreProducto)) {
            System.out.println("El producto " + nombreProducto + " no existe en el inventario.");
            return;
        }

        Producto productoExistente = inventarioMap.get(nombreProducto);

        if (nuevaCantidad >= 0) {
            productoExistente.cantidad = nuevaCantidad;
            System.out.println("Stock actualizado correctamente para el producto: " + nombreProducto);
        } else {
            System.out.println("La cantidad debe ser mayor o igual a cero.");
        }

        

     }

     public static void registrarEntrada(HashMap<String, Producto> inventarioMap, String nombreProducto, int cantidadEntrada) {
        if (inventarioMap == null) {
            System.out.println("El inventario no está inicializado.");
            return;
        }
            
        if (nombreProducto == null || nombreProducto.isEmpty()) {
            System.out.println("El nombre del producto no puede ser nulo o vacio. ");
            return;
        }
        if  (!inventarioMap.containsKey(nombreProducto)) {
            System.out.println("El producto " + nombreProducto + " no existe en el inventario. ");
            return;
        }
       
        Producto productoExistente = inventarioMap.get(nombreProducto);

         if (cantidadEntrada > 0) {
            productoExistente.cantidad += cantidadEntrada;
            System.out.println("Entrada registrada correctamente para " + nombreProducto + " . Unidades ingresadas: " + cantidadEntrada);
        } else {
            System.out.println("La cantidad debe ser mayor a Cero");
        }
        

        }

        public static void registrarSalida(HashMap<String, Producto> inventarioMap, String nombreProducto, int cantidadSalida) {
          
            if (inventarioMap == null) {
                System.out.println("El inventario no está inicializado.");
                return;
            }

            if (nombreProducto == null || nombreProducto.isEmpty()) {
                System.out.println("El nombre del producto no puede ser nulo o vacio. ");
                return;
            }
          
            if (!inventarioMap.containsKey(nombreProducto)) {
                System.out.println("El producto " + nombreProducto + " no existe en el inventario.");
                return;
            }

            
        Producto productoExistente = inventarioMap.get(nombreProducto);


        if (cantidadSalida <= 0) {
                System.out.println("La cantidad de salida debe ser mayor a cero.");
                return;
        }

         if (productoExistente. cantidad >= cantidadSalida) {
                productoExistente.cantidad -= cantidadSalida;
                System.out.println("Salida registrada correctamente para " + nombreProducto);
            } else {
                System.out.println("No hay suficiente stock disponible ");
            }
        }

        public static void mostrarProductosBajoStock(HashMap<String, Producto> inventarioMap, int limiteStock) {
            if (inventarioMap == null) {
                    System.out.println("El inventario no está inicializado. ");
                    return;
            }

        if (limiteStock < 0) {
                 System.out.println("El límite de stock no puede ser negativo.");
                 return;
            }

        if (inventarioMap.isEmpty()) {
            System.out.println("No hay productos registrados en el inventario.");
            return;
            }

            boolean encontrado = false;

        for (Map.Entry<String, Producto> entrada : inventarioMap.entrySet()) {
            String nombreProducto = entrada.getKey();
            int cantidadProducto = entrada.getValue().cantidad;

            if (cantidadProducto <= limiteStock) {
                encontrado = true;
                System.out.println("Producto: " + nombreProducto);
                System.out.println("Cantidad disponible: " + cantidadProducto);
            }  
        }

         if (!encontrado) {
            System.out.println("No hay productos con stock bajo.");
        }
        
    }

    public static double calcularValorInventario(HashMap<String, Producto> inventarioMap) {

        if (inventarioMap == null) {
            System.out.println("El inventario no esta inicializado");
            return 0.0; 
        }

        double valorTotal = 0.0;

        for (Producto producto : inventarioMap.values()) {
            valorTotal += producto.precio * producto.cantidad;
            
        }

        return valorTotal;
    }
}