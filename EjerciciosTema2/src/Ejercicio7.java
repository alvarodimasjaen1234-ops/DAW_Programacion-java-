import bpc.daw.objetos.DepositoAgua;

public class Ejercicio7 {
    public static void main(String[] args) {
       DepositoAgua depositoAgua1 = new DepositoAgua (15,50);
       int capacidadActual = depositoAgua1.getCantidadActual();
       int capcidadMaxima = depositoAgua1.getCapacidadMaxima();
       double total = capcidadMaxima*100 / capacidadActual;

        System.out.println("El tanto por ciento es: " + total );

        depositoAgua1.dibujar();
    }
}
