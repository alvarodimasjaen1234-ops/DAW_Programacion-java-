import examen.misterio.*;

import java.time.LocalDate;
import java.time.LocalTime;

public class Ejercicio3 {
    public static void main(String[] args) {

        //Creo la mansión
        Mansion mansion=Mansion.getMasion();

        //Creo las personas
        Personas personas=mansion.getPersonas();

        //Habitacion
        Habitaciones habitaciones=new Habitaciones();




        //pregunto a la persona
       /*
       / String persona=sospechoso.preguntar("¿Cómo te llamas");

        sospechoso.preguntar("¿Qué relación tenías con Fulanito Perry?");
        sospechoso.preguntar("¿Dónde asesinarion a Fulanito Perry?");
        sospechoso.preguntar("¿A qué hora asesinaron a Fulanito Perry?"); */





        //creo las habitaciones (b)
        mansion.getHabitacion(Habitaciones.BIBLIOTECA);
        mansion.getHabitacion(Habitaciones.COCINA);
        mansion.getHabitacion(Habitaciones.ENTRADA);
        mansion.getHabitacion(Habitaciones.ESTUDIO);
        mansion.getHabitacion(Habitaciones.JARDIN);
        mansion.getHabitacion(Habitaciones.RECIBIDOR);
        mansion.getHabitacion(Habitaciones.SALA_MUSICAL);
        mansion.getHabitacion(Habitaciones.SALA_TE);
        mansion.getHabitacion(Habitaciones.SALA_TV);
        mansion.getHabitacion(Habitaciones.SALON);

        //descubrir la fecha
        //Creo los sospechosos
        Sospechoso sospechoso= personas.getSospechoso(1);
        Sospechoso sospechoso2= personas.getSospechoso(2);
        Sospechoso sospechoso3= personas.getSospechoso(3);
        Sospechoso sospechoso4= personas.getSospechoso(5);
        Sospechoso sospechoso5= personas.getSospechoso(6);
        //le pregunto a los sospechosos(b)
        sospechoso.preguntarLugar(LocalDate.now(), LocalTime.now());
        sospechoso2.preguntarLugar(LocalDate.now(), LocalTime.now());
        sospechoso3.preguntarLugar(LocalDate.now(), LocalTime.now());
        sospechoso4.preguntarLugar(LocalDate.now(), LocalTime.now());
        sospechoso5.preguntarLugar(LocalDate.now(), LocalTime.now());

        //recorrer las habitaciones







        //f
        try {
            EquipoVideoVigilancia equipoVideoVigilancia=new EquipoVideoVigilancia(6);
            //enciendo la cámara
            equipoVideoVigilancia.setEncendido(true);
            //antes le paso el set momento para saber la fecha y hora del momento que quiero ver
            //tengo que pasarle cada habitación que quiero ver
           // equipoVideoVigilancia.setCintaVideo(Habitaciones.BIBLIOTECA);
            //muestro la camara con mostrarCámara
            //devuelvo una captura con getCaptura


        } catch (EquipoVideoVigilanciaException e) {
            System.out.println(e.getMessage());
        }

        //Acuso al asesino con acusacion y policia
    }
}
