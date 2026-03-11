import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;

public class ejercicio3 {
    public static void main(String[] args) {
        Map<String,Integer> tarjetas=new HashMap<>();
        tarjetas.put("pepe", 1495);
        tarjetas.put("pepe", 2732);
        tarjetas.put("pepe", 1946 );
        tarjetas.put("pepe", 3213);
        tarjetas.put("maikel", 1234);
        tarjetas.put("maikel", 4123);
        tarjetas.put("maikel", 3412);
        tarjetas.put("maikel", 2341);
        tarjetas.put("petronila", 9213);
        tarjetas.put("petronila", 6363);
        tarjetas.put("petronila",3561);
        tarjetas.put("petronila", 1268);
        System.out.println("Introduce tu nombre");
        String nombre=new Scanner(System.in).nextLine();
        if(tarjetas.containsKey(nombre)) {
            tarjetas.get(nombre);

        }
    }
}
