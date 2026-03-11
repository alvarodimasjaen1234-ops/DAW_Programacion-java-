package repaso;

import bpc.daw.objetos.DepositoAgua;

public class ejercicio7 {
    public static void main(String[] args) {
        DepositoAgua depositoAgua=new DepositoAgua(15,50);
        int cantidadActual= depositoAgua.getCantidadActual();
        int cantidadMaxima= depositoAgua.getCapacidadMaxima();
        double porcentajeLitros=cantidadActual*100.0/cantidadMaxima;
        System.out.println("El porcentaje ocupado sera: " +  porcentajeLitros + "%");

        depositoAgua.dibujar();
    }
}
