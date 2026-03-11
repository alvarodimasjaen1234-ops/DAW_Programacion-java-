import java.net.InetAddress;
import java.net.UnknownHostException;
import java.util.Scanner;

public class Ejercicio28 {
    public static void main(String[] args) {
        //primero pedimos al usuario un nombre de red
        System.out.println("Dime un equipo de la red");
        String equipo=new Scanner(System.in).nextLine();
        //creamos un hostname para que nos devuela el nombre del equipo
        try {
            InetAddress hostname=InetAddress.getByName(equipo);

            System.out.println("La ip de es " + hostname  );

        } catch (UnknownHostException e) {
            System.out.println("No se puedo econtrar la dirección IP" + e.getMessage());;
        }

    }
}
