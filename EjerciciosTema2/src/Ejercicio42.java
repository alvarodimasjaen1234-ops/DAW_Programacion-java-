public class Ejercicio42 {
    public static void main(String[] args) {
        //Creamos los números random y pongo la fórmula para obtener un número aleatorio a partir de los siguientes valores
        double numero=29+ (65-29)*Math.random();
        //Creo el long para que el número sea entero
        long resultadoRedondeado= Math.round(numero);
        System.out.println(resultadoRedondeado);
    }
}
