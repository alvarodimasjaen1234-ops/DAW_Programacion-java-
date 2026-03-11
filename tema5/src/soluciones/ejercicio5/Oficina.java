package tema5.ejercicio5;

import java.time.LocalDate;
import java.util.ArrayList;

public class Oficina {
    public String nombre;
    public ArrayList<Persona> trabajadores;
    public Oficina(String nombre){
        //this.nombre = nombre;
        //this.trabajadores = new ArrayList<>();
        this(nombre,0);
    }
    public Oficina(String nombre, int tipo){
        if(tipo>=0) {
            this.nombre =nombre;
            this.trabajadores = new ArrayList<>();

            switch(tipo){
                case 3:   // añade a Ana (no hay break y así el case 3 incluirá también el 2)
                    this.trabajadores.add(new Persona("Ana Díaz Díaz", new DNI("33333333P"),1200,LocalDate.of(1985,5,21)));
                case 2:   // añade a Luis
                    this.trabajadores.add(new Persona("Luis López López",new DNI("22222222J"),1000,LocalDate.of(1995,9,10)));
                case 1:   // añade a Antonio
                    this.trabajadores.add(new Persona("Antonio Pérez Pérez",new DNI("11111111H"),900, LocalDate.of(2000,2,28)));
                case 0: // no añade nada
            }
        }

    }
    public Oficina(){
        this("Industrias DAW",3);
    }
}
