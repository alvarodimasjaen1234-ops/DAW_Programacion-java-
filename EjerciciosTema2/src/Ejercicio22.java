import bpc.daw.objetos.TarjetaCredito;
public class Ejercicio22 {
    public static void main(String[] args) {
        TarjetaCredito tarjeta = new TarjetaCredito(5000, 1111);
        //Mostrar la información por pantalla
        System.out.println("Información de la tarjeta:" + "\n" + tarjeta + "€");
        //Sacar 2000€ usando la contraseña
        try {
            int saldo= tarjeta.getSaldo(1111);
            System.out.println("Saldo actual de la cuenta: " + "\n" +  saldo + "€");
            tarjeta.sacarDinero(2000, 1111);
            int saldo2= tarjeta.getSaldo(1111);
            System.out.println("El saldo de la cuenta es:" + saldo2);
        } catch (Exception e) {
            System.out.println("No se puede sacar dinero: " + e.getMessage());
        }
    }
}
