package models;

public class CuentaSync {
    private int saldo;

    public CuentaSync(int saldoInicial) {
        this.saldo = saldoInicial;
    }

    public synchronized void depositar(int cantidad){
        int nuevoSaldo = saldo + cantidad;

        saldo = nuevoSaldo;
    }

    public synchronized int getSaldo() {
        return saldo;
    }
}
