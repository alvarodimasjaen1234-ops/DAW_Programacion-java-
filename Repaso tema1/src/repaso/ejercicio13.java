package repaso;

import java.util.Scanner;

public class ejercicio13 {
    public static void main(String[] args) {
        System.out.println("Introduce las horas");
        int horas=new Scanner(System.in).nextInt();

        System.out.println("Introduce los minutos");
        int minutos=new Scanner(System.in).nextInt();

        System.out.println("Introduce los segundos");
        int segundos=new Scanner(System.in).nextInt();

        minutos+=horas*60; //minutos= minutos + horas*60
        segundos+=minutos*60; //segundos = segundos + minutos*60

        System.out.println("Los segundos que hay en total son: " + segundos);
    }
}
