package examen;

import jd.personajes.lib.Habitacion;
import jd.personajes.lib.NombreHabitacion;
import jd.personajes.lib.Persona;

import java.awt.*;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public class EquipoVideovigilancia {
    private Graphics graphics;
    private List<Camara>camaras;
    public static final int LIMITE_CAMARAS=6;

    public EquipoVideovigilancia(Graphics g){
        this.camaras=new ArrayList<>();
    }

//    public boolean añadirCamaraHabitacion(Habitacion h) {
//        this.camaras.add(this.h);
//    }
//    public void  encender(){
//
//    }
    public void apagar(){

    }
    public boolean estaEncendido(){

    }
    public int getNumeroCamarasAveriadas(){

    }
    public int repararCamarasAveriadas(){

    }
    public void verCamaras(LocalDateTime momento){

    }
    public void verCamaras(LocalDateTime inicio, int duracion){

    }
    public void verCamaras(int duracion){

    }
    public void reproducir(CintaVideo c){

    }

}
