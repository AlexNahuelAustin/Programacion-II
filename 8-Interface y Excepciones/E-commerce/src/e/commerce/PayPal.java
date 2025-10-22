package e.commerce;

public class PayPal  implements PagoConDescuento{

    private static final double DESCUENTO = 0.98;
    private String email;

    public PayPal() {
    }

    @Override
    public double aplicarDescuento(double monto) {
        return monto * DESCUENTO;
        }

    @Override
    public void procesarPago(double monto) {
        System.out.println("*************************************");
        System.out.println("Procesando su pago: $" + monto);
         }
    
}
