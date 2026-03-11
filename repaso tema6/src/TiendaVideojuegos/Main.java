package TiendaVideojuegos;

public class Main {
    public static void main(String[] args) {
        Tienda tienda=new Tienda();
        VideoJuego videoJuego1=new VideoJuego(new DatosJuego("Elden Ring",60.0),Plataforma.PC);
        VideoJuego videoJuego2=new VideoJuego(new DatosJuego("Zelda Breath of the Wild",59.99),Plataforma.SWITCH);
        VideoJuego videoJuego3=new VideoJuego(new DatosJuego("Halo Infinite",45.0),Plataforma.XBOX);
        VideoJuego videoJuego4=new VideoJuego(new DatosJuego("God of War",70.0),Plataforma.PLAYSTATION);

        tienda.agregarJuego(videoJuego1);
        tienda.agregarJuego(videoJuego2);
        tienda.agregarJuego(videoJuego3);
        tienda.agregarJuego(videoJuego4);

        tienda.mostrarCatalogo();
    }
}
