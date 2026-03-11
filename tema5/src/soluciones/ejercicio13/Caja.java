package soluciones.ejercicio13;

public class Caja {
    private boolean abierto;
    private String mensaje;

    //constructores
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

    //métodos de instancia
    public void abrir(){
        this.abierto=true;
    }

    public void cerrar(){
        this.abierto=false;
    }

    public boolean esAbierta(){
        return this.abierto;
    }

    public String getMensaje(){
        String resultado=null;
        if (this.abierto) {
            resultado=this.mensaje;
        }
        return resultado;
    }
}
