package edificios;

import java.util.ArrayList;
import java.util.List;
import java.util.NoSuchElementException;

public class Hotel extends Edificio{
    private List<String> clientes;
    private int maximo;
    public Hotel(String d, int np, int m){
        super(d,np);
        if(m<0){
            throw new IllegalArgumentException("Cantidad máxima de clientes errónea");
        }
        this.clientes = new ArrayList<>();
        this.maximo = m;
    }
    public void añadirCliente(String c){
        if(this.clientes.size()==this.maximo){
            throw new IllegalArgumentException("No se pueden añadir más clientes");
        }
        this.clientes.add(c);
    }
    public void retirarCliente(String c){
        /*
         * boolean resultado = this.clientes.remove(c);
         * if(!resultado){
         *   throw new NoSuchElementException("El cliente no existe");
         * }
         */
        if(!this.clientes.contains(c)){
            throw new NoSuchElementException("El cliente no existe");
        }
        this.clientes.remove(c);
    }
}
