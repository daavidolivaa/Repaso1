package es.etg.dam;

public class Multiplicacion implements Runnable {

    private int x;
    private int y;
    private int resultado;

    public Multiplicacion(int x, int y) {
        this.x = x;
        this.y = y;
    }

    @Override
    public void run() {
        resultado = x * y;
    }

    public int getResultado() {
        return resultado;
    }
}
