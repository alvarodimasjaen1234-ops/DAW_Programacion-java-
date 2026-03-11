import java.io.IOException;
import java.net.InetAddress;
import java.net.UnknownHostException;
import java.util.Scanner;

public class Ejericio27 {
    public static void main(String[] args) {
        System.out.println("Dime una dirección IP");
        String IP = new Scanner(System.in).nextLine();
        System.out.println("Dime un número timeout");
        String timeout = new Scanner(System.in).nextLine();

        try {
            InetAddress equipo = InetAddress.getByName(IP);
            System.out.println("La ip es " + equipo + "..." );
        } catch (Exception e) {
            System.out.println("La dirección IP no es válida");

        }
    }
}