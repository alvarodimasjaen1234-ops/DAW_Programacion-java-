package repaso;

import bpc.daw.objetos.Caja;

public class ejercicio9 {
    public static void main(String[] args) {
        Caja caja = new Caja("Bienvenidos al instituto");
        String mensaje;
        mensaje = caja.getMensaje();
        System.out.println("El contenido de la caja cerrada es: " + mensaje);
        caja.abrirCaja();
        mensaje = caja.getMensaje();
        System.out.println("El contenido de la caja abierta es: " + mensaje);


    }
}
