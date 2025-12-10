class PayPal extends MetodoPago {

    public PayPal(double saldoInicial) {
        super(saldoInicial);
    }

    @Override
    public void realizarPago(double monto) {
        double comision = monto * 0.02; // 2% de comisión
        double total = monto + comision;

        if (saldoDisponible >= total) {
            saldoDisponible -= total;
            System.out.println("Pago con PayPal: -$" + monto + " (comisión: $" + comision + ")");
        } else {
            System.out.println("Error: Saldo insuficiente en PayPal");
        }
    }
}