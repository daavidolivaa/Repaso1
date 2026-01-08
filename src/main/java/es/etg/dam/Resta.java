package es.etg.dam;

public class Resta implements Runnable {

    private int a;
    private int b;
    private int resultado;

    public Resta(int a, int b) {
        this.a = a;
        this.b = b;
    }

    @Override
    public void run() {
        resultado = a - b;
    }

    public int getResultado() {
        return resultado;
    }
}
