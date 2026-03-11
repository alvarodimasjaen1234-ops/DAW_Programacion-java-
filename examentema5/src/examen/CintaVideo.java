package examen;

import jd.personajes.lib.Habitacion;

import java.time.LocalDateTime;

public record CintaVideo(LocalDateTime inicio, int duracion, Habitacion[]habitaciones) {
    public CintaVideo{
        if (inicio().isBefore(LocalDateTime.now())) {
            throw new IllegalArgumentException("El momento de inicio tiene que ser antes que el actual");
        }
        if (habitaciones == null || habitaciones.length > 6) {
            throw new IllegalArgumentException("El número de habitaciones es incorrecto");
        }
    }
}
