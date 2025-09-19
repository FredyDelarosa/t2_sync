import models.CuentaSync;

public class Main {
    public static void main(String[] args) throws InterruptedException {
        CuentaSync cuenta = new CuentaSync(1000);

        Runnable deposito200 = () -> cuenta.depositar(200);
        Runnable deposito300 = () -> cuenta.depositar(300);
        Runnable deposito500 = () -> cuenta.depositar(500);

        Thread t1 = new Thread(deposito200);
        Thread t2 = new Thread(deposito300);
        Thread t3 = new Thread(deposito500);

        t1.start();
        t2.start();
        t3.start();

        t1.join();
        t2.join();
        t3.join();

        System.out.println("Saldo esperado: $2000");
        System.out.println("Saldo real: $" + cuenta.getSaldo());
    }
}