package e.commerce;

public class ECommerce {

    public static void main(String[] args) {
      
        Cliente persona1 = new Cliente("Juan", "Juanii01H@---");
        PagoConDescuento pago1 = new TarjetaCredito("9878-0058-1157-8989");
        
        Pedido p = new Pedido("Pendiente", persona1, pago1);
        p.agregarProducto(new Producto("Play Station 5", 2100000));
        p.agregarProducto(new Producto("Auriculares", 250000));
        
        p.cambiarEstado("Procesando...");
        double totalDescuento = pago1.aplicarDescuento(p.calcularTotal());
        pago1.procesarPago(totalDescuento);
    }
    
}
