package repaso;

import java.io.IOException;
import java.net.InetAddress;
import java.net.UnknownHostException;
import java.util.Scanner;

public class ejercicio27 {
    public static void main(String[] args) {
        String ip;

        System.out.println("Escriba una dirección IP");
        ip=new Scanner(System.in).nextLine();
        System.out.println("Escriba el tiempo de timeout (en milisegundos)");
        int timeout=new Scanner(System.in).nextInt();

        try {
            InetAddress inetAddress=InetAddress.getByName(ip);
            System.out.println("Haciendo ping a " + ip + "..." + inetAddress.isReachable(timeout));
        } catch (UnknownHostException e) {
            System.out.println(e.getMessage());
        } catch (IOException e) {
            System.out.println(e.getMessage());
        }
    }
}
