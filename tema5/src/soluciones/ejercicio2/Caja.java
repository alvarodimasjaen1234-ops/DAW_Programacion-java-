package tema5.ejercicio2;

public class Caja {
    public boolean abierto;
    public String mensaje;

    public Caja(){
        this(false,"Viva el tema 4");
    }
    public Caja(String mensaje){
        this(false,mensaje);
    }
    public Caja(boolean abierto,String mensaje){
        this.abierto = abierto;
        this.mensaje = mensaje;
    }
}
