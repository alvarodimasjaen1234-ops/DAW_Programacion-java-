package soluciones.ejercicio14;

import soluciones.ejercicio10.CuentaCorriente;
import soluciones.ejercicio10.DNI;

import java.time.LocalDate;

public class Persona {
    private String nombre;
    private DNI dni;
    private double sueldo;
    private CuentaCorriente cuenta;
    private LocalDate fechaNacimiento;

    public Persona(String n, DNI d, double s, LocalDate fn){
        this.nombre = n;
        this.dni = d;
        this.sueldo = s;
        this.fechaNacimiento = fn;
        this.cuenta = new CuentaCorriente();
    }
    public Persona(String n, int numDNI, char letraDNI, double s, LocalDate fn){
        this(n,new DNI(numDNI,letraDNI),s,fn);
    }
    public Persona(String n, DNI d){
        this(n,d,900,LocalDate.now().minusYears(20));
    }
    public Persona(String n, int numDNI, char letraDNI){
        this(n,new DNI(numDNI,letraDNI));
    }
    public void aumentarSueldo(int porcentaje){
        this.sueldo+=this.sueldo*porcentaje/100;
    }
    public void cobrarSueldo(){
        this.cuenta.añadirDinero((int)(this.sueldo));
    }

    //métodos de instancia
    public String getNombre(){
        return this.nombre;
    }
    public DNI getDni(){
        return this.dni;
    }
    public double getSueldo(){
        return this.sueldo;
    }
    public LocalDate getFechaNacimiento(){
        return this.fechaNacimiento;
    }
    public CuentaCorriente getCuentaCorriente(){
        return this.cuenta;
    }
    public boolean esMayorEdad(){
        if (this.fechaNacimiento.plusYears(18).isBefore(LocalDate.now())||this.fechaNacimiento.plusYears(18).isEqual(LocalDate.now()) ){
            return true;
        }else {
            return false;
        }
    }
    public boolean tieneDinero(){
        if (this.cuenta.saldo > 0) {
            return true;
        }else {
            return false;
        }
    }
    public boolean esMileurista(){
        return this.sueldo<1200;
    }
}
