package ejercicios;

import java.io.IOException;
import java.net.InetAddress;
import java.net.UnknownHostException;
import java.time.Duration;
import java.time.Instant;
import java.util.Scanner;

public class Ejercicio22 {
    public static void main(String[] args) {
        //Pregunto al usuario una dirección IP
        System.out.println("Introduce una dirección IP");
        String ip=new Scanner(System.in).nextLine();

        System.out.println("Introduce el número de veces que quieres hacer un ping");
        int num=new Scanner(System.in).nextInt();

        try {
            InetAddress inetAddress=InetAddress.getByName(ip);
            String host= inetAddress.getHostName();

            System.out.println("Haciendo ping a " + host + " ["+ip+"]");


                for (int i = 0; i < num; i++) {
                    boolean ping=false;
                   Instant instantInicio=Instant.now();
                    try {
                         ping = inetAddress.isReachable(1000);

                    } catch (IOException e) {
                        System.out.println(e.getMessage());
                    }

                    Instant instantFinal = Instant.now();
                    Duration duration = Duration.between(instantInicio, instantFinal);
                    System.out.println("Respuesta desde " + ip + ":" + " tiempo= " + ping + " " + duration);
                }



        } catch (UnknownHostException e) {
            System.out.println(e.getMessage());
        }

    }
}
