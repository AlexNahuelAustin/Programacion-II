package e.commerce;

public class TarjetaCredito implements PagoConDescuento {

    private static final double DESCUENTO = 0.97;
    private String numeroTarjeta;

    public TarjetaCredito(String numeroTarjeta) {
        this.numeroTarjeta = numeroTarjeta;
    }

       @Override
    public void procesarPago(double monto) {
       System.out.println("-----------------------");
        System.out.println("Procensando pago....... $" + monto);
    }
    
    @Override
    public double aplicarDescuento(double monto) {
        return monto * DESCUENTO;
    }

 

}
