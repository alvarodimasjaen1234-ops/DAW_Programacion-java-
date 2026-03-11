import java.time.Duration;
import java.time.Instant;
import java.util.Random;

public class Ejercicio46 {
    public static void main(String[] args) {
        //1 Hacer pausa aleatoria entre 0 y 10 segundos
        Random random=new Random();
        int numero= random.nextInt(10);

        Instant instantInicial= Instant.now();


        try {
            Thread.sleep(numero*1000);

        }catch (Exception e){
            System.out.println(e.getMessage());

        }
        Instant instantFinal=Instant.now();
        Duration duration= Duration.between(instantInicial,instantFinal);
        long segundos= duration.getSeconds();
        System.out.println(numero + segundos);
    }
}