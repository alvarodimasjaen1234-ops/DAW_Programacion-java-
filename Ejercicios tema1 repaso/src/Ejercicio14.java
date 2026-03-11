public class Ejercicio14 {
    public static void main(String[] args) {
        double euros=1;

        double cambioDolares=1.42;
        double cambioLibras=87.13/100;
        double cambioYens=113.86;
        double cambioPesetas=166.386;

        System.out.println("El cambio de euros a dolares es: " + euros*cambioLibras + "$");
        System.out.println("El cambio de euros a libras es: " + euros*cambioLibras + "Libras");
        System.out.println("El cambio de euros a Yens es: " + euros*cambioYens);
        System.out.println("El cambio de euros a Pesetas es: " + euros*cambioPesetas);
    }
}
