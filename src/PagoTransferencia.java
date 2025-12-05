public class PagoTransferencia implements MetodoPago, Verificable{
    private String numeroCuenta;
    private String banco;
    private String titular;

    public PagoTransferencia(String numeroCuenta, String banco, String titular) {
        this.numeroCuenta = numeroCuenta;
        this.banco = banco;
        this.titular = titular;
    }

    @Override
    public boolean validar() {
        if (numeroCuenta.length() == 10){
            System.out.println("Validacion exitosa");
            return true;
        }
        System.out.println("Numero cuenta invalida");
        return false;
    }

    @Override
    public boolean procesarPago(double monto, String referencia) {
        System.out.println("Pago procesado: $"+monto+"\nReferencia: "+referencia);
        return true;
    }

    @Override
    public String generarComprobante() {
        return "TRANSFERENCIA A"+numeroCuenta;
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
