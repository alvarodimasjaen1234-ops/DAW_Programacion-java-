import java.util.Scanner;

public class Ejercicio05 {
    public static void main(String[] args) {
        System.out.println("Introduce la altura del pozo:");
        int altPozo = new Scanner(System.in).nextInt();
        System.out.println("Introduce la cantidad de metros diarios que cae la rana:");
        int metros = new Scanner(System.in).nextInt();

        int metrosSube = 3;
        int metrosCae = metros - metrosSube;

        if (metrosSube < 3) {
            System.out.println("La rana no puede caer mas de 3 m al día" );

        } else {
            metrosSube = 3;
            System.out.println("¿Cuántos días tardará la rana en salir del pozo?" );
        }
    }
}