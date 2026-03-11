package repaso;

import bpc.daw.objetos.DepositoAgua;

public class ejercicio8 {
    public static void main(String[] args) {
        DepositoAgua depositoAgua1=new DepositoAgua(15,20);
        DepositoAgua depositoAgua2=new DepositoAgua(5,20);

        System.out.println("Este es el primer deposito antes de quitarle los 5 litros");
        depositoAgua1.dibujar();
        System.out.println("Este es el segundo deposito antes de añadirle los 5 litros");
        depositoAgua2.dibujar();

        depositoAgua1.retirarLitro();
        depositoAgua1.retirarLitro();
        depositoAgua1.retirarLitro();
        depositoAgua1.retirarLitro();
        depositoAgua1.retirarLitro();

        depositoAgua2.añadirLitro();
        depositoAgua2.añadirLitro();
        depositoAgua2.añadirLitro();
        depositoAgua2.añadirLitro();
        depositoAgua2.añadirLitro();

        System.out.println("Este es el primer deposito después de quitarle los 5 litros");
        depositoAgua1.dibujar();
        System.out.println("Este es el segundo deposito después de añadirle los 5 litros");
        depositoAgua2.dibujar();
    }
}
