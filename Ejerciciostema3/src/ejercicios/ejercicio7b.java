package ejercicios;

import bpc.daw.objetos.DepositoAgua;

import java.util.Random;

public class ejercicio7b {
    public static void main(String[] args) {
        Random random=new Random();
        DepositoAgua depositoAgua=new DepositoAgua(random.nextInt(0,101),100 );
        System.out.println("Cantidad de litros inicial:" + depositoAgua.getCantidadActual());
        int litrosAñadidos=0;
        boolean repetir=true;
        while (repetir){
            if (depositoAgua.getCantidadActual() == 100) {
                repetir=false;
            }else {
                depositoAgua.añadirLitro();
                litrosAñadidos++;
            }
        }
        System.out.println("Litros añadidos: " + litrosAñadidos);
    }
}
