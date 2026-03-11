package soluciones.ejercicio27;

import soluciones.ejercicio10.DNI;
import soluciones.ejercicio10.Persona;

import java.time.LocalDate;
import java.util.ArrayList;

public class Oficina {
    private String nombre;
    private ArrayList<Persona> trabajadores;

    public Oficina(String nombre){
        //this.nombre = nombre;
        //this.trabajadores = new ArrayList<>();
        this(nombre,0);
    }
    public Oficina(String nombre, int tipo)throws IllegalArgumentException{

        if(tipo<0 || tipo>3) {
            throw new IllegalArgumentException("El tipo de la oficina debe estar entre 0 y 3");
        }
        this.nombre=nombre;
        this.trabajadores=new ArrayList<>();
            /*
            if(tipo>=1 && tipo<=3){
                this.trabajadores.add(new Persona("Antonio Pérez Pérez",new DNI("11111111H"),900, LocalDate.of(2000,2,28)));
                if(tipo>=2){
                    this.trabajadores.add(new Persona("Luis López López",new DNI("22222222J"),1000,LocalDate.of(1995,9,10)));
                }
                if(tipo==3){
                    this.trabajadores.add(new Persona("Ana Díaz Díaz", new DNI("33333333P"),1200,LocalDate.of(1985,5,21)));
                }
            }*/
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
    public Oficina(){
        this("Industrias DAW",3);
    }
    public void añadirEmpleado(Persona p){
        this.trabajadores.add(p);
    }
    public void añadirEmpleado(String nombre, String DNI, double sueldo, LocalDate fechaNac){
        //this.trabajadores.add(new Persona(nombre,new DNI(DNI),sueldo,fechaNac));
        this.añadirEmpleado(new Persona(nombre,new DNI(DNI),sueldo,fechaNac));
        //está mejor hecho llamando al primer método añadirEmpleado. Así toda la funcionalidad
        //por ejemplo, si hubiese que implementar alguna protección para algún parámetro, eso sólo
        //lo haría en el primero y lo reutilizaría en el segundo
    }

    //métodos de instancia
    public int getTotalEmpleados(){
        return this.trabajadores.size();
    }
//    public int getTotalEmpleadosMileuristas(){
//        int contador=0;
//
//        for(Persona p: trabajadores){
//
//        }
//    }
//    public double getSueldoMedio()throws IOException {
//
//    }

    public static Oficina getOficinaVacia(){
        return new Oficina("Oficina vacia",0);
    }
    public static Oficina getOficinaPequeña(){
        return new Oficina("Oficina pequeña",1);
    }
    public static Oficina getOficinaMediana(){
        return new Oficina("Oficna mediana",2);
    }
    public static Oficina getOficinaGrande(){
        return new Oficina("Oficina grande",3);
    }

}
