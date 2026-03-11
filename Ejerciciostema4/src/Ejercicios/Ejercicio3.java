package Ejercicios;


import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Ejercicio3 {
    public static void main(String[] args) {
        System.out.println("Introduce un número entre 1 y 12");
        String num = new Scanner(System.in).nextLine();
        if(num.matches("\\d+")){
            int mes = Integer.parseInt(num);
            if(mes<1 || mes>12){
                System.out.println("El número debe estar entre 1 y 12");
            }else{
                int year = LocalDate.now().getYear();

                LocalDate fecha = LocalDate.of(year,mes,1);
                int numDias = fecha.lengthOfMonth();
                List<LocalDate> fechas = new ArrayList<>();
                for(int i=1; i<=numDias; i++){
                    fechas.add(LocalDate.of(year,mes,i));
                }
                for(int i=0; i<fechas.size(); i++){
                    System.out.println(fechas.get(i));
                }
                System.out.println("Tamaño de la lista con todas las fechas: " + fechas.size());
            }
        }else{
            System.out.println("No has introducido un número entero positivo");
        }
        /*
         * El número es incorrecto si se introduce cualquier cosa que no sea un número entero. Ahora mismo
        * la única forma de hacerlo era con excepciones y  capturar una RuntimeException en realidad no es buena idea.        *  La forma buena es el uso de expresiones
        * regulares. La versión alternativa del ejercicio sería usar el método matches y pasando como parámetro
        * un patrón. Ejemplos

            La expresión regular sería algo así:

            \\d+             if(cadena.matches("\\d+"))

            para que incluya positivos y negativos:

            -?\\d+

            O números con decimales:

            \\d+(\\.\\d+)?

            O números con decimales positivos y negativos

            -?\\d+(\\.\\d+)?
            *
            * cuando se hacen expresiones regulares el punto significa "carácter cualquiera" y la "d"
            * simplemente significa "una letra d". Por eso, cuando se le pone la \\ cambia el significado y \\. significa
            * "un punto" y \\d significa "un dígito de 0 a 9"

        */
    }
}
