package alquiler;

public class Main {
    public static void main(String[] args) {
        Coche coche=new Coche("1234BBB",30.0,false);
        double precioFinal=coche.calcularAlquiler(3);
        System.out.println("El precio total para 3 días es:" + precioFinal + "€");
    }
}
