package equipodefútbol;

import java.util.SplittableRandom;

public class Empleado {
    private String nombre;
    private double sueldo;
    private double dinero;

    public Empleado(String n, double s){
        this.nombre=n;
        this.sueldo=s;
    }
    public double getSueldo(){
        return this.sueldo;
    }

    public double getDinero() {

        return dinero;
    }
    public void cobrar(){

    }
}
