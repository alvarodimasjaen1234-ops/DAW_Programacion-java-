package repaso;

public class ejercicio40 {
    public static void main(String[] args) {
        Runtime runtime=Runtime.getRuntime();
        System.out.println("Los procesadores de mi ordenador son: " + runtime.availableProcessors() + "\n" +
        "La cantidad de memoria total es: " + runtime.totalMemory());
    }
}
