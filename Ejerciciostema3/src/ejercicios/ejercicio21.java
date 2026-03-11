package ejercicios;

import bpc.daw.consola.CapaTexto;
import bpc.daw.consola.Consola;

public class ejercicio21 {
    public static void main(String[] args) {
        //Creo la consola
        Consola consola = new Consola();
        CapaTexto capaTexto = consola.getCapaTexto();

        int y=0;

        for (int i = 1; i <= 20; i++) {
            if (i <= 20 && i>=11) {
                capaTexto.print(y,35,i+">En clase no se juega");
                y=y+1;

            } else {
                capaTexto.print(y,0,i+">En clase no se juega");
                y=y+1;
            }
        }
        try {
            Thread.sleep(10000);
        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
    }
}
