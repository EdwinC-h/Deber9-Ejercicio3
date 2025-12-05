public class PagoTarjeta implements MetodoPago, Reembolsable, Verificable{
    private String numeroTarjeta;
    private String cvv;
    private String fechaExpiracion;
    private String titular;

    public PagoTarjeta(String numeroTarjeta, String cvv, String fechaExpiracion, String titular) {
        this.numeroTarjeta = numeroTarjeta;
        this.cvv = cvv;
        this.fechaExpiracion = fechaExpiracion;
        this.titular = titular;
    }

    @Override
    public boolean validar() {
        if (cvv.length() == 3 && !fechaExpiracion.equals("EXPIRADA")){
            System.out.println("Validacion exitosa");
            return true;
        }
        System.out.println("Validacion fallida");
        return false;
    }

    @Override
    public boolean procesarPago(double monto, String referencia) {
        System.out.println("Pago procesado: $"+monto+"\nReferencia: "+referencia);
        return true;
    }

    @Override
    public String generarComprobante() {
        return "TARJETA -xxxx-"+numeroTarjeta.substring(numeroTarjeta.length()-4);
    }

    @Override
    public boolean procesarDevolucion(double monto, String motivo) {
        System.out.println("Devolucion procesada: $"+monto);
        System.out.println("Motivo: "+motivo);
        return true;
    }

    @Override
    public int diasParaDevolucion() {
        return 30;
    }

    @Override
    public boolean verificarIdentidad(String documento) {
        System.out.println("Identidad verificada: CI:."+documento);
        return true;
    }

    @Override
    public boolean esSeguro() {
        System.out.println("Metodo de pago seguro");
        return true;
    }
}
