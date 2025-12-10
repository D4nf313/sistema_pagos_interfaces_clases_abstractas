abstract class MetodoPago implements Pago {
    protected double saldoDisponible;

    public MetodoPago(double saldoInicial) {
        this.saldoDisponible = saldoInicial;
    }

    @Override
    public void reembolsarPago(double monto) {
        saldoDisponible += monto;
        System.out.println("Reembolso realizado: +$" + monto);
    }


    @Override
    public abstract void realizarPago(double monto);


    public double getSaldoDisponible() {
        return saldoDisponible;
    }


}