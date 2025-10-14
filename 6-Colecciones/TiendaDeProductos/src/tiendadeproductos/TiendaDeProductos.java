package tiendadeproductos;

import java.util.List;

public class TiendaDeProductos {

    public static void main(String[] args) {
        // Creamo el objeto Inventario
        Inventario almacen = new Inventario();

        // Creamos cada producto 
        Producto producto1 = new Producto("A0001", "Fideos", 1500, 20, CategoriaProducto.ALIMENTOS);
        Producto producto2 = new Producto("RP850", "Camisa polo", 350000, 7, CategoriaProducto.ROPA);
        Producto producto3 = new Producto("ET100", "Celular Xiaomi", 985000, 3, CategoriaProducto.ELECTRONICA);
        Producto producto4 = new Producto("A0002", "Arroz", 950, 25, CategoriaProducto.ALIMENTOS);
        Producto producto5 = new Producto("HH5454", "Jabon de piso", 3550, 14, CategoriaProducto.HOGAR);
        Producto producto6 = new Producto("HH9898", "Trapo de piso", 200, 40, CategoriaProducto.HOGAR);
        Producto producto7 = new Producto("ET500", "Play Station 5", 2000000, 2, CategoriaProducto.ELECTRONICA);
        Producto producto8 = new Producto("RP900", "Remera Addidas", 80000, 10, CategoriaProducto.ROPA);
        Producto producto9 = new Producto("A0003", "Pure de papa instataneo", 1100, 17, CategoriaProducto.ALIMENTOS);
        Producto producto10 = new Producto("A0004", "Atun", 2150, 15, CategoriaProducto.ALIMENTOS);
        Producto producto11 = new Producto("ET740", "Impresora HP", 290000, 1, CategoriaProducto.ELECTRONICA);

        // Llamamos al metodo para mostrar la informacion unica de cada producto. 
        producto1.mostrarInfo();
        producto5.mostrarInfo();
        producto9.mostrarInfo();

        // Agremamos el producto a la lista
        almacen.agregarProducto(producto1);
        almacen.agregarProducto(producto2);
        almacen.agregarProducto(producto3);
        almacen.agregarProducto(producto4);
        almacen.agregarProducto(producto5);
        almacen.agregarProducto(producto6);
        almacen.agregarProducto(producto7);
        almacen.agregarProducto(producto8);
        almacen.agregarProducto(producto9);
        almacen.agregarProducto(producto10);
        almacen.agregarProducto(producto11);

        // Invamos el metodo para la lista de pruducto
        almacen.listarProductos();

        // Buscamos el id y guardamos en una variable la id y usamos un if para ver si se encontro el producto
        Producto encontrado = almacen.buscarProductoPorId("RP850");
        if (encontrado != null) {
            encontrado.mostrarInfo();
        } else {
            System.out.println("Producto no encontrado");
        }

        // Invocamos el metodo para borrar un producto
        almacen.eliminarProducto("RP850");

        //Actualizamos uno de productos
        almacen.actualizarStock("ET100", 4);

        //  Mostramos por consola la filtracion por categoria
        List<Producto> filtro = almacen.filtrarPorCategoria(CategoriaProducto.ALIMENTOS);
        System.out.println("PRODUCTOS ELECTRÓNICOS ");
        for (Producto producto : filtro) {
            producto.mostrarInfo();
        }

        // Mostramos por consola el stock total
        almacen.obtenerTotalStock();

        //almacen.obtenerProductoConMayorStock();
        List<Producto> filtroPrecio = almacen.filtrarProductosPorPrecio(1000, 3000);
        for (Producto filtroProducto : filtroPrecio) {
            filtroProducto.mostrarInfo();

        }
        almacen.mostrarCategoriasDisponible();
    }

}
