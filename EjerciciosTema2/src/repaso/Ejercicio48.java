package repaso;

import bpc.daw.objetos.MarcadorMejorado;

public class Ejercicio48 {
    public static void main(String[] args) {
        //Creo el marcador
        MarcadorMejorado marcadorMejorado=new MarcadorMejorado("Estudiantes", "CB Granada");
        //Registro las siguientes canastas
        marcadorMejorado.anotarCanasta(MarcadorMejorado.CANASTA_LOCAL , MarcadorMejorado.NORMAL);
        marcadorMejorado.anotarCanasta(MarcadorMejorado.CANASTA_VISITANTE , MarcadorMejorado.TRIPLE);
        marcadorMejorado.anotarCanasta(MarcadorMejorado.CANASTA_LOCAL , MarcadorMejorado.NORMAL);
        marcadorMejorado.anotarCanasta(MarcadorMejorado.CANASTA_VISITANTE , MarcadorMejorado.NORMAL);
        marcadorMejorado.anotarCanasta(MarcadorMejorado.CANASTA_VISITANTE , MarcadorMejorado.TRIPLE);
        marcadorMejorado.anotarCanasta(MarcadorMejorado.CANASTA_LOCAL , MarcadorMejorado.TIRO_LIBRE);
        marcadorMejorado.anotarCanasta(MarcadorMejorado.CANASTA_LOCAL , MarcadorMejorado.TIRO_LIBRE);
        marcadorMejorado.anotarCanasta(MarcadorMejorado.CANASTA_VISITANTE , MarcadorMejorado.NORMAL);


        //Nombre equipo local y puntos
        String equipoLocal=marcadorMejorado.getNombreLocal();
        int puntosLocal= marcadorMejorado.getPuntosLocal();

        //Nobre equipo visitante y puntos
        String equipoVisitante= marcadorMejorado.getNombreVisitante();
        int puntosVisitante= marcadorMejorado.getPuntosVisitante();

        //El equipo que va ganando
        String equipoGanador= marcadorMejorado.getNombreEquipoGanador();
        //El equipo que va perdiendo es
        String equipoPerdedor= marcadorMejorado.getNombreEquipoPerdedor();

        //Lo muestro por pantalla
        System.out.println("El nombre del equipo local y sus puntos son: " + equipoLocal + " . " + puntosLocal + " puntos ");
        System.out.println("El nombre del equipo visitante y sus puntos son: " + equipoVisitante + " . " + puntosVisitante + " puntos ");
        System.out.println("El equipo ganador es: " + equipoGanador);
        System.out.println("El equipo perdedor es: " + equipoPerdedor);















    }
}
