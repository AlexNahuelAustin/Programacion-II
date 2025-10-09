package tiendadeproductos;

import java.util.ArrayList;
import java.util.List;

public class Inventario {

    private List<Producto> productos;

    public Inventario() {
        this.productos = new ArrayList<>();
    }

    public void listarProductos() {
        System.out.println("Inventario de la tienda");
        for (Producto producto : productos) {
            System.out.println("");
            System.out.println("Identificador del producto: " + producto.getId());
            System.out.println("Nombre del producto: " + producto.getNombre());
            System.out.println("Precio del producto: " + producto.getPrecio());
            System.out.println("Cantidad del producto: " + producto.getCantidad());
            System.out.println("Categoria del producto: " + producto.getCategoria());
            System.out.println("---------------------------");

        }

    }

    public void agregarProducto(Producto p) {
        if (p != null && !productos.contains(p)) {
            productos.add(p);
        }
    }

    public Producto buscarProductoPorId(String id) {
        Producto idEncontrado = null;
        int i = 0;
        while (i < productos.size() && !this.productos.get(i).getId().equals(id)) {
            i++;
        }
        if (i < productos.size()) {
            idEncontrado = this.productos.get(i);
        }

        return idEncontrado;

    }

    public Producto eliminarProducto(String id) {
        Producto productoABorrar = buscarProductoPorId(id);
        if (productoABorrar != null) {
            System.out.println("Producto eliminado:");
            productoABorrar.mostrarInfo();
            this.productos.remove(productoABorrar);
        } else {
            System.out.println(" Producto con ID '" + id + "' no encontrado");
        }
        return productoABorrar;
    }

    public Producto actualizarStock(String id, int nuevaCantidad) {
        Producto producto = buscarProductoPorId(id);
        if (producto != null) {
            producto.setCantidad(nuevaCantidad);
            producto.mostrarInfo();
        } else {
            System.out.println("Id incorrecta");
        }
        return producto;
    }

    public List<Producto> filtrarPorCategoria(CategoriaProducto categoria) {
        List<Producto> productosFiltrados = new ArrayList<>();
        for (Producto producto : productos) {
            if (producto.getCategoria().equals(categoria)) {
                productosFiltrados.add(producto);

            }
        }
        return productosFiltrados;
    }

    public void obtenerTotalStock() {
        int totalStock = 0;
        for (Producto stock : productos) {
            totalStock += stock.getCantidad();

        }
        System.out.println("Total del stock disponible: " + totalStock);
    }

    public void obtenerProductoConMayorStock() {
        Producto maxStock = productos.get(0);
        for (Producto producto : productos) {
            if (producto.getCantidad() > maxStock.getCantidad()) {
                maxStock = producto;
            }
        }
        maxStock.mostrarInfo();
    }

    public List<Producto> filtrarProductosPorPrecio(double min, double max) {
        List<Producto> FiltroDePrecio = new ArrayList<>();
        for (Producto producto : productos) {
            if (min <= producto.getPrecio() && producto.getPrecio() <= max) {
                FiltroDePrecio.add(producto);
            }
        }
        return FiltroDePrecio;
    }

    public void mostrarCategoriasDisponible() {
        CategoriaProducto[] categorias = CategoriaProducto.values();
        System.out.println("---------------------------------------------------");
        for (CategoriaProducto categoria : categorias) {
            System.out.println(categoria.name() + ": " + categoria.getDescripcion());
        }
        System.out.println("---------------------------------------------------");
    }

}
