package repaso;

import java.net.InetAddress;
import java.net.UnknownHostException;
import java.util.Scanner;

public class ejercicio27b {
    public static void main(String[] args) {
        System.out.println("Introduce un nombre de equipo");
        String equipo=new Scanner(System.in).nextLine();
        try {
            InetAddress inetAddress=InetAddress.getByName(equipo);
            System.out.println("La IP de  " + equipo + " es " + inetAddress.getHostAddress());
        } catch (UnknownHostException e) {
            System.out.println(e.getMessage());
        }

    }
}
