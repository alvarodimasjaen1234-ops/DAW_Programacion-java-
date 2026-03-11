package soluciones.ejercicio38;

public interface Adinerado {
    public static int TRANSFERENCIA_MINIMA=1526;
    public abstract double getDineroTotal();
    public abstract boolean añadirDinero(int cantidad);
    public abstract boolean retirarDinero(int cantidad);

    default boolean tieneDinero(){
        return getDineroTotal() > 0;
    }

    default boolean transferirHacia(Adinerado receptor, double cantidad){
        if (cantidad < TRANSFERENCIA_MINIMA) {
            return false;
        }

        if (!this.retirarDinero((int) cantidad)) {
            return false;
        }

        if (!receptor.añadirDinero((int) cantidad)) {
            this.añadirDinero((int) cantidad);
            return false;
        }
        return true;
    }

    default boolean transferirDesde(Adinerado emisor,double cantidad){
        if (cantidad < TRANSFERENCIA_MINIMA) {
            return false;
        }

        if (!emisor.retirarDinero((int) cantidad)) {
            return false;
        }

        if (!this.añadirDinero((int) cantidad)) {
            emisor.añadirDinero((int) cantidad);
            return false;
        }
        return true;
    }

    public static boolean transferir(Adinerado emisor,Adinerado receptor, double cantidad){
        if (cantidad < TRANSFERENCIA_MINIMA) {
            return false;
        }

        if (!emisor.retirarDinero((int) cantidad)) {
            return false;
        }

        if (!receptor.añadirDinero((int) cantidad)) {
            emisor.añadirDinero((int) cantidad);
            return false;
        }
        return true;
    }
}
