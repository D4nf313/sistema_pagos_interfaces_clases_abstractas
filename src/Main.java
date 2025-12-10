public class Main {
    public static void main(String[] args) {
        System.out.println("=== SISTEMA DE PAGOS ===\n");

        // 1. Crear instancias con diferentes saldos
        TarjetaCredito tarjeta = new TarjetaCredito(1000.0);
        PayPal paypal = new PayPal(500.0);
        TransferenciaBancaria transferencia = new TransferenciaBancaria(200.0);

        // 2. Realizar pagos y mostrar saldos

        // Tarjeta de Crédito
        System.out.println("--- Tarjeta de Crédito ---");
        System.out.println("Saldo inicial: $" + tarjeta.getSaldoDisponible());
        tarjeta.realizarPago(200.0);
        System.out.println("Saldo después del pago: $" + tarjeta.getSaldoDisponible());

        // Intento de pago sin saldo suficiente
        tarjeta.realizarPago(900.0);
        System.out.println("Saldo: $" + tarjeta.getSaldoDisponible());

        // Reembolso
        tarjeta.reembolsarPago(100.0);
        System.out.println("Saldo después del reembolso: $" + tarjeta.getSaldoDisponible());

        // PayPal
        System.out.println("\n--- PayPal ---");
        System.out.println("Saldo inicial: $" + paypal.getSaldoDisponible());
        paypal.realizarPago(100.0); // Debería cobrar 2% de comisión
        System.out.println("Saldo después del pago: $" + paypal.getSaldoDisponible());

        // Reembolso en PayPal
        paypal.reembolsarPago(50.0);
        System.out.println("Saldo después del reembolso: $" + paypal.getSaldoDisponible());

        // Transferencia Bancaria
        System.out.println("\n--- Transferencia Bancaria ---");
        System.out.println("Saldo inicial: $" + transferencia.getSaldoDisponible());
        transferencia.realizarPago(50.0); // Debería cobrar $5 de comisión
        System.out.println("Saldo después del pago: $" + transferencia.getSaldoDisponible());

        // Intento de pago sin saldo suficiente (considerando comisión)
        transferencia.realizarPago(160.0); // Necesitaría $165 en total
        System.out.println("Saldo final: $" + transferencia.getSaldoDisponible());

        // Reembolso en Transferencia
        transferencia.reembolsarPago(30.0);
        System.out.println("Saldo después del reembolso: $" + transferencia.getSaldoDisponible());
    }
}