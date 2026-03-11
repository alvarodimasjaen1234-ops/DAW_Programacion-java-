package soluciones.ejercicio38;

public class Monedero implements Adinerado{
    private double dinero;

    public Monedero(){
        this.dinero=0;
    }

    @Override
    public double getDineroTotal() {
        return dinero;
    }

    @Override
    public boolean añadirDinero(int cantidad) {
        if (dinero + cantidad <= 1000) {
            dinero+=cantidad;
            return true;
        }
        return false;
    }

    @Override
    public boolean retirarDinero(int cantidad) {
        if (cantidad <= dinero) {
            dinero-=cantidad;
            return true;
        }
        return false;
    }
}
