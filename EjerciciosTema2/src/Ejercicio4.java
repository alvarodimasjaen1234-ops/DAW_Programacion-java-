import bpc.daw.mario.*;

public class Ejercicio4 {
    public static void main(String[] args){
        Luigi l1 = new Luigi(500);
        Mario m1 = new Mario (l1,0);

        //coordenadas de mario
        int xMario = m1.getX();
        int yMario = m1.getY();
        //coordenadas de luigi
        int xLuigi = l1.getX();
        int yLuigi = l1.getY();
        //Muestro las coordenadas por pantalla
        System.out.println("Coordenadas de Mario: (" + xMario + "," + yMario + ")");
        System.out.println("Coordenadas de Luigi: (" + xLuigi + "," + yLuigi + ")");

    }
}
