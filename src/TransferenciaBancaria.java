class TransferenciaBancaria extends MetodoPago {

    public TransferenciaBancaria(double saldoInicial) {
        super(saldoInicial);
    }

    @Override
    public void realizarPago(double monto) {
        double comisionFija = 5.0; // $5 fijos por transacción
        double total = monto + comisionFija;

        if (saldoDisponible >= total) {
            saldoDisponible -= total;
            System.out.println("Transferencia Bancaria: -$" + monto + " (comisión fija: $" + comisionFija + ")");
        } else {
            System.out.println("Error: Saldo insuficiente para Transferencia Bancaria");
        }
    }
}