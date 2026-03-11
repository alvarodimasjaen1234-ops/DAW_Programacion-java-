import java.util.Scanner;

public class Ejercicio26 {
    public static void main(String[] args) {
        System.out.println("¿Cuántos segundos quieres esperar?");
      long segundos = new Scanner(System.in).nextLong();
      try {
          Thread.sleep(segundos*100);
          System.out.println("Programa finalizado");
      }catch (Exception e){
          System.out.println(e.getMessage());
      }
    }
}