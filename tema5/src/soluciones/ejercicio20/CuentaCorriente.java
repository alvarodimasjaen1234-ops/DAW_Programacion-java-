package soluciones.ejercicio20;

import java.io.IOException;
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
    public CuentaCorriente(int numero, double saldo){
        this.numero = numero;
        this.saldo = saldo;
    }
    public void añadirDinero(int cantidad){
        this.saldo += cantidad;
    }
    public void retirarDinero(int cantidad)throws IOException {
        if (cantidad > this.saldo) {
            throw new IOException("La cantidad que debes de retirar tiene que ser menor a la del saldo");
        }
        if(this.saldo>=cantidad){
            this.saldo -= cantidad;
        }
    }
}
