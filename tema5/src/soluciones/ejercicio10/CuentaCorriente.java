package soluciones.ejercicio10;

import java.util.Random;

public class CuentaCorriente {
    public int numero;
    public double saldo;
    public CuentaCorriente(){
        this(new Random().nextInt(0,1000),0);
    }
    public CuentaCorriente(int numero){
        this(numero, 0);
    }
    public CuentaCorriente(int numero,double saldo){
        this.numero = numero;
        this.saldo = saldo;
    }
    public void añadirDinero(int cantidad){
        if(cantidad>0) {
            this.saldo += cantidad;
        }
    }
    public void retirarDinero(int cantidad){
        if(this.saldo>=cantidad){
            this.saldo -= cantidad;
        }
    }
}
