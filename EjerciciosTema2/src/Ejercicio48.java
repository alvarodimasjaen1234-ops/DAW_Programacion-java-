import bpc.daw.objetos.MarcadorMejorado;

public class Ejercicio48 {
    public static void main(String[] args) {
        //Creo el partido
        MarcadorMejorado marcador=new MarcadorMejorado("Estudiantes","CB Granada");
        marcador.anotarCanasta(MarcadorMejorado.CANASTA_LOCAL,MarcadorMejorado.NORMAL);
        marcador.anotarCanasta(MarcadorMejorado.CANASTA_VISITANTE,MarcadorMejorado.TRIPLE);
        marcador.anotarCanasta(MarcadorMejorado.CANASTA_LOCAL,MarcadorMejorado.NORMAL);
        marcador.anotarCanasta(MarcadorMejorado.CANASTA_VISITANTE,MarcadorMejorado.NORMAL);
        marcador.anotarCanasta(MarcadorMejorado.CANASTA_VISITANTE,MarcadorMejorado.TRIPLE);
        marcador.anotarCanasta(MarcadorMejorado.CANASTA_LOCAL,MarcadorMejorado.TIRO_LIBRE);
        marcador.anotarCanasta(MarcadorMejorado.CANASTA_LOCAL,MarcadorMejorado.TIRO_LIBRE);
        marcador.anotarCanasta(MarcadorMejorado.CANASTA_VISITANTE,MarcadorMejorado.NORMAL);
        //Mostrar nombre equipo local y puntos
        String equipoLocal= marcador.getNombreLocal();
        int puntosLocal=marcador.getPuntosLocal();
        //Mostrar nombre equipo visitante y puntos
        String equipoVisitante= marcador.getNombreVisitante();
        int puntosVisitante=marcador.getPuntosVisitante();
        //El equipo que va ganando
        String equipoGanador= marcador.getNombreEquipoGanador();
        //El equipo que va perdiendo
        String equipoPerdedor= marcador.getNombreEquipoPerdedor();
        System.out.println("El nombre del equipo local y sus puntos es: " + equipoLocal + "." + puntosLocal);
        System.out.println("El nombre del equipo visitante y sus puntos es:" + equipoVisitante + "." + puntosVisitante);
        System.out.println("El equipo ganador es: " + equipoGanador);
        System.out.println("El quipo perdedor es: " + equipoPerdedor);










    }
}
