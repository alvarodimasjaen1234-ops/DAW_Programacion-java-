package repaso;

import java.util.Scanner;

public class ejercicio13b {
    public static void main(String[] args) {
        System.out.println("Introduce la hora");
        int hora=new Scanner(System.in).nextInt();
        System.out.println("Introduce los minutos");
        int minutos=new Scanner(System.in).nextInt();
        System.out.println("Introduce los segundos");
        int segundos=new Scanner(System.in).nextInt();
        int horaintroducidas= hora*3600;
        int minutosintroducidos= minutos*60;
        int segundosintroducidos= segundos;
        int total= horaintroducidas+minutosintroducidos+segundosintroducidos;
        System.out.println("El numero total de segundos son " + total );
    }
}
