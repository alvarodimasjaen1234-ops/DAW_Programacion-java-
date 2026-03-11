public class Ejercicio40 {
    public static void main(String[] args) {
        //1 Obtenemos el objeto de la clase Runtime
        Runtime runtime= Runtime.getRuntime();
        //2 Obtenemos el número de procesadores
        int procesadores= Runtime.getRuntime().availableProcessors();
        //3 Obtenemos la cantidad total de memoria
        long memoria=Runtime.getRuntime().totalMemory();
        //Imprimimos por pantalla
        System.out.println("El número de procesadores es: " + procesadores);
        System.out.println("La cantidad total de memoria es: " + memoria + " bytes ");
    }
}
