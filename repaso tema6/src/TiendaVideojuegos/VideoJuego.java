package TiendaVideojuegos;

public class VideoJuego implements Vendible{
    private DatosJuego datos;
    private Plataforma plataforma;

    public VideoJuego(DatosJuego datos,Plataforma plataforma){
        this.plataforma=plataforma;
        this.datos=datos;
    }

    @Override
    public double calcularPrecioFinal() {
        if (plataforma == Plataforma.PC) {
            return datos.precioBase()-10 * 0.90;
        }else {
            return datos.precioBase();
        }
    }
    @Override
    public String toString(){
        return datos.titulo() + " (" + plataforma + ") - " + calcularPrecioFinal() + "€";
    }
}
