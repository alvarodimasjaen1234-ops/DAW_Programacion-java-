package ejercicios;

import bpc.daw.objetos.DepositoAgua;

public class ejercicio19 {
    public static void main(String[] args) {
        //Crear deposito de agua
        DepositoAgua depositoAgua=new DepositoAgua(0,1000);
        //Dibujar deposito de agua
        depositoAgua.dibujar();

        for (int i = 0; i <1000 ; i++) {
            depositoAgua.añadirLitro();

        }

        depositoAgua.dibujar();
    }

}
