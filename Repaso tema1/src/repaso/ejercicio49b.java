package repaso;

public class ejercicio49b {
    public static void main(String[] args) {
        int numero=12345;
        int numeroPremiado=48695;
        int primeraCifraNumero=numero/10000;
        int primeraCifraNumeroPremiado= numeroPremiado/10000;
        int ultimaCifraNumero=numero%10;
        int ultimaCifraNumeroPremiado=numeroPremiado%10;

        if (numero==numeroPremiado){
            System.out.println("El numero coincide con el número premiado");
        }
        if (primeraCifraNumero==primeraCifraNumeroPremiado){
            System.out.println("Tiene reintegro");
        }
        if (ultimaCifraNumero==ultimaCifraNumeroPremiado){
            System.out.println("Tiene reintegro");
        }
    }
}
