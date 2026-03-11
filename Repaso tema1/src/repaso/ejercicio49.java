package repaso;

public class ejercicio49 {
    public static void main(String[] args) {
        int numero=12345;
        int numeroPremiado=41445;
        int ultimaCifraNumeroPremiado= numeroPremiado % 10;
        int ultimaCifraNumero= numero % 10;
        int primeraCifraNumero=numero/10000;
        int primeraCifraNumeropremiado=numeroPremiado/10000;

        if (numero==numeroPremiado){
            System.out.println("El numero: " + numero + " ha sido premiado ");
        }
        if (primeraCifraNumero==primeraCifraNumeropremiado){
            System.out.println("Tiene reintegro");
        }

        if (ultimaCifraNumero==ultimaCifraNumeroPremiado){
            System.out.println("Tiene reintegro");
        }
    }
}
