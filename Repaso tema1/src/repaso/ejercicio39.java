package repaso;

import java.util.Scanner;

public class ejercicio39 {
    public static void main(String[] args) {
        System.out.println("Escribe tu nota númerica");
        double nota=new Scanner(System.in).nextDouble();

        if(nota<0 || nota>10){
            System.out.println("Nota incorrecta");
        }else if(nota<5){
            System.out.println("SUSPENSO");
        }else if(nota<6){
            System.out.println("SUFICIENTE");
        }else if(nota<7){
            System.out.println("BIEN");
        }else if(nota<9){
            System.out.println("NOTABLE");
        }else if(nota<10){
            System.out.println("SOBRESALIENTE");
        }else{
            System.out.println("MATRÍCULA");
        }

    }
}
