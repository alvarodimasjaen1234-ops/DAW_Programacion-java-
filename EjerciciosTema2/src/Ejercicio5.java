import bpc.daw.mario.*;

public class Ejercicio5 {
    public static void main(String[] args){
        Cañon c1 = new Cañon(500,100);
        Cañon c2 = new Cañon (550,100);

        //El primer cañon dispara dos veces
        c1.disparar(400,400);
        c1.disparar(400,450);
        //El segundo cañon dispara
        c2.disparar(500,500);
        c2.disparar(500,550);
        c2.disparar(500,600);
        //métodos que devulven la información
        int disparos = c1.getTotalDisparosRealizados();
        System.out.println("¿Cuántas veces has disparado el c1? : " + disparos);
        int disparos2 = c2.getTotalDisparosRealizados();
        System.out.println("¿Cuántas veces has disparado el c2? : " + disparos2);
    }

}
