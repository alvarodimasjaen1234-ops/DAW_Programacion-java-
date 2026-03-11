import bpc.daw.objetos.TarjetaCredito;

public class Ejercicio23 {
    public static void main(String[] args) {
        //Creo la tarjeta de crédito
        TarjetaCredito tarjeta=new TarjetaCredito(1000,2222);
        try {
            //Muestro la información de la cuenta
            System.out.println("La información de la cuenta es: " + "\n" + tarjeta.getSaldo(2222) + "€");
            //Ingreso 100€ y vuelvo a mostrar la infromación
            tarjeta.ingresarDinero(100);
            System.out.println("Cantidad ingresada: " + tarjeta.getSaldo(100) + "€");
            tarjeta.sacarDinero(2800,2222);
            System.out.println("Total de dinero sacado: " + tarjeta.getSaldo(2800) +  "€");
        }catch (Exception e){
            System.out.println("No se puede sacar dinero: " + e.getMessage());
        }
    }
}
