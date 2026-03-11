package soluciones.ejercicio12;

import java.util.Random;

public class CuentaCorriente {
    public int numero;
    public double saldo;
    public CuentaCorriente(){
        this.numero = new Random().nextInt(0,1000);
        this.saldo = 0;
    }
    public CuentaCorriente(int numero){
        this.numero = numero;
        this.saldo = 0;
    }
    public CuentaCorriente(int numero,double saldo){
        this.numero = numero;
        this.saldo = saldo;
    }
    public void añadirDinero(int cantidad){
        this.saldo += cantidad;
    }
    public void retirarDinero(int cantidad){
        if(this.saldo>=cantidad){
            this.saldo -= cantidad;
        }
    }
}
