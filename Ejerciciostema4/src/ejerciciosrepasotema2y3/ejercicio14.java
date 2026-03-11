package ejerciciosrepasotema2y3;

public class ejercicio14 {
    public static void main(String[] args) {
        System.out.println("Voy a esperar 2 segundos");

        try {
            Thread.sleep(2000);
        } catch (InterruptedException e) {
            System.out.println(e.getMessage());
        }

        System.out.println("He terminado de esperar");
    }
}
