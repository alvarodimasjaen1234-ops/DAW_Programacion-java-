package com.animales;

import javax.swing.text.Position;
import java.awt.*;
import java.io.IOException;
import java.io.PrintWriter;
import java.time.LocalDate;

public class Perro {
    //variables estáticas
    private static int totalPerros=0;
    //Otra forma
//    static {
//        Perro.totalPerros=0;
//    }
    //variables de instancia
    private String nombre;
    private int edad;
    private String raza;
    private Point posición;
    private boolean hambriento;

    //constructores
    public Perro(String n, int e, String r) {
        this(n, e, r, 0, 0, true);
    }

    public Perro(String n, int e, String r, Point p, boolean h) {
        this.nombre = n;
        this.edad = e > 0 ? e : 1;
        this.raza = r;
        this.posición = p;
        this.hambriento = h;
        Perro.totalPerros=0;
    }

    public Perro(String n, int e, String r, int x, int y, boolean h) {
        this(n, e, r, new Point(x, y), h);
    }

    //métodos de instancia
    public void setNombre(String nuevoNombre) {
        this.nombre = nuevoNombre;
    }

    public String getNombre() {
        return this.nombre;
    }

    public int getEdad() {
        return this.edad;
    }

    public String getRaza() {
        return this.raza;
    }

    public Point getPosición() {
        return this.posición;
    }

    public boolean getHambriento() {
        return this.hambriento;
    }

    public void setEdad(int e) {
        if (e > 0) {
            this.edad = e;
        } else {
            throw new IllegalArgumentException("Edad negativa");
        }
    }

    public void setHambriento(boolean h){
        this.hambriento=h;
    }

    public void comer() throws IOException {
        if (this.hambriento) {
            this.hambriento=false;
        }else {
            throw new IOException("No puede comer porque no tiene hambre");
        }
    }

    public void guardar(String ruta)throws IOException{
        PrintWriter pr=new PrintWriter(ruta);
        pr.println(this.nombre);
        pr.println(this.edad);
        pr.println(this.raza);
        pr.close();
    }
    public static int getTotalPerros(){
        return Perro.totalPerros;
    }


}

