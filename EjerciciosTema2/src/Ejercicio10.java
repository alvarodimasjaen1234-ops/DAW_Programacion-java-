import bpc.daw.objetos.Caja;
public class Ejercicio10 {
    public static void main(String[] args){
        Caja micaja1 = new Caja("Hola mundo");

        micaja1.abrirCaja();

        String mensaje1 = micaja1.getMensaje();
        System.out.println("Mensaje original: " + mensaje1);

        micaja1.cambiarMensaje("Buenas noches");
        String mensaje2 = micaja1.getMensaje();
        System.out.println("Mensaje cambiado: " + mensaje2  );
    }
}

