import java.util.Scanner;

public class Ejercicio04 {
    public static void main(String[] args){
        System.out.println("Introduce el número entero");
        final double PI=3.14159;
        int radio=new Scanner(System.in).nextInt();
        if (radio>0){
            double volumen = 4* PI* radio * radio*radio/3;
            System.out.println("El volumen de la esfera con radio " + radio + "es" + volumen);

        }else {
            System.out.println("El radio debe ser positivo");
        }

    }
}
