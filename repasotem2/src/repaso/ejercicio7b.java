package repaso;

import bpc.daw.objetos.DepositoAgua;

public class ejercicio7b {
    public static void main(String[] args) {
        DepositoAgua depositoAgua1 = new DepositoAgua(15, 50);
        int cantidadActual = depositoAgua1.getCantidadActual();
        int capacidadTotal = depositoAgua1.getCapacidadMaxima();
        double porcentajeLitros = cantidadActual*100.0/capacidadTotal ;
        System.out.println("El porcentaje ocupado sera: " +  porcentajeLitros + "%");

        depositoAgua1.dibujar();
    }
}
