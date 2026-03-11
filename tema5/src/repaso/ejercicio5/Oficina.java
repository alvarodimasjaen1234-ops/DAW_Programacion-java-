package repaso.ejercicio5;

import java.time.LocalDate;
import java.util.ArrayList;

public class Oficina {
    public String nombre;
    public ArrayList<Persona>trabajadores;
    public Oficina(String nombre){
        this(nombre,0);
    }
    public Oficina(String nombre,int tipo){
        if (tipo >= 0) {
            this.nombre=nombre;
            this.trabajadores=new ArrayList<>();

            switch (tipo){
                case 3:
                    this.trabajadores.add(new Persona("Ana Díaz Díaz",new DNI("33333333P"),1200, LocalDate.of(2000,2,28)));
                case 2:
                    this.trabajadores.add(new Persona("Luis López López",new DNI("22222222J"),1000, LocalDate.of(1995,9,10)));
                case 1:
                    this.trabajadores.add(new Persona("Antonio Pérez Pérez",new DNI("11111111H"),900, LocalDate.of(2000,2,28)));
                case 0:
            }
        }
    }
    public Oficina(){
        this("Industrias DAW",3);
    }
}
