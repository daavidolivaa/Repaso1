package es.etg.dam;

public class App {

    public static void main(String[] args) throws InterruptedException {

        int a = 1;
        int b = 3;
        int c = 2;
        int d = 7;

        Multiplicacion mult1 = new Multiplicacion(a, d);
        Multiplicacion mult2 = new Multiplicacion(c, b);

        Thread hilo1 = new Thread(mult1);
        Thread hilo2 = new Thread(mult2);

        hilo1.start();
        hilo2.start();

        hilo1.join();
        hilo2.join();

        Resta resta = new Resta(mult1.getResultado(), mult2.getResultado());
        Thread hiloResta = new Thread(resta);

        hiloResta.start();
        hiloResta.join();

        int determinante = resta.getResultado();

        System.out.println("Determinante = " + determinante);

        if (determinante != 0) {
            System.out.println("La matriz es invertible");
        } else {
            System.out.println("La matriz NO es invertible");
        }
    }
}
