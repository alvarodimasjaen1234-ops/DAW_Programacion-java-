import bpc.daw.objetos.Caja;

public class Ejercicio11 {
    public static void main(String[] args){
        Caja micaja1 = new Caja("Hola mundo");
        Caja micaja2 = new Caja("Buenos días");

        micaja1.abrirCaja();
        micaja2.abrirCaja();

        String mensaje1 = micaja1.getMensaje();
        String mensaje2 = micaja2.getMensaje();

        micaja1.cambiarMensaje(mensaje2);
        micaja2.cambiarMensaje(mensaje1);

        String nuevomensaje1 = micaja1.getMensaje();
        String nuevomensaje2 = micaja2.getMensaje();

        System.out.println(micaja1.getMensaje());
        System.out.println(micaja2.getMensaje());
    }
}
