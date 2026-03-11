package ejemplo.interfaces;

import java.util.List;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        System.out.println("""
                Elige un personage
                    1.Persona
                    2.Delfín
                    3.Pulpo
                """);
        int opcion=new Scanner(System.in).nextInt();
        Nadador nadador=switch (opcion){
            case 1 -> new Persona();
            case 2 -> new Delfin();
            case 3 -> new Pulpo();
            default -> throw new IllegalArgumentException("Personaje incorrecto");
        };
        nadador.nadar();

        Saltador[] saltadores= {new Persona(),new Delfin(),new Delfin(), new Persona()};
        for (Saltador s: saltadores){
            s.saltar();
        }
    }
}
