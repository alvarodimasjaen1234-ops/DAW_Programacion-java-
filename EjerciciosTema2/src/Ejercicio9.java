import bpc.daw.objetos.Caja;

public class Ejercicio9 {
    public static void main(String[] args) {
        Caja micaja1 = new Caja("Bienvenidos al instituto");
        String mensaje = micaja1.getMensaje();
        micaja1.abrirCaja();
        String mensaje2 = micaja1.getMensaje();
        System.out.println(mensaje +"\n" +  mensaje2);


    }
}

