public class Main {
    public static void main(String[] args) {

        System.out.println("=== PROCESAMIENTO DE PAGOS ===");
        System.out.println("--- Pago con Tarjeta de Crédito ---");
        PagoTarjeta tarjeta = new PagoTarjeta("1234565678", "123", "2026", "Edwin");
        tarjeta.validar();
        tarjeta.verificarIdentidad("1234567890");
        tarjeta.esSeguro();
        tarjeta.procesarPago(250, "TXN-001");
        System.out.println("Comprobante: " + tarjeta.generarComprobante() + "-TXN-001\n");

        System.out.println("--- Pago con PayPal ---");
        PagoPayPal paypal = new PagoPayPal("ejemplito@email.com", "TOKEN123");
        paypal.validar();
        paypal.procesarPago(180, "TXN-002");
        System.out.println("Comprobante: " + paypal.generarComprobante() + "-TXN-002");
        System.out.println();
        System.out.println("--- Pago con Transferencia ---");
        PagoTransferencia trans = new PagoTransferencia("1234567890", "Pichincha", "Edwin");
        trans.validar();
        trans.verificarIdentidad("0987654321");
        trans.esSeguro();
        trans.procesarPago(500, "TXN-003");
        System.out.println("Comprobante: " + trans.generarComprobante() + "-TXN-003");

        System.out.println("=== Procesamiento de devoluciones ===");

        System.out.println("--- Devolución Tarjeta ---");
        tarjeta.procesarDevolucion(50, "Producto defectuoso");
        System.out.println("Días permitidos: " + tarjeta.diasParaDevolucion() + " días");

        System.out.println("--- Devolución Transferencia ---");
        System.out.println("Este método de pago no permite devoluciones");

        double totalProcesado = 250 + 180 + 500;
        double totalDevuelto = 50;
        System.out.println();
        System.out.println("Total procesado: $" + totalProcesado);
        System.out.println("Total devuelto: $" + totalDevuelto);
        System.out.println("Total: $" + (totalProcesado - totalDevuelto));
    }
}
