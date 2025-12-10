// 1. Clase TarjetaCredito
class TarjetaCredito extends MetodoPago {

    public TarjetaCredito(double saldoInicial) {
        super(saldoInicial);
    }

    @Override
    public void realizarPago(double monto) {
        if (saldoDisponible >= monto) {
            saldoDisponible -= monto;
            System.out.println("Pago con Tarjeta de Crédito: -$" + monto);
        } else {
            System.out.println("Error: Saldo insuficiente en Tarjeta de Crédito");
        }
    }
}




