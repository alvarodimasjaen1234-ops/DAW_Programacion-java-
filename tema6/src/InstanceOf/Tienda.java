package InstanceOf;

import java.util.ArrayList;
import java.util.List;

public class Tienda {
    private List<Animal>tienda;
    public Tienda(){
        this.tienda=new ArrayList<>();
        this.tienda.add(new Perro("Max",150));
        this.tienda.add(new Canario("Piolín",70));
        this.tienda.add(new Canario("Kiwi",80));
        this.tienda.add(new Roedor("Jerry",60));
        this.tienda.add(new Canario("Lucas",55));
    }
    public Animal getAnimal(int pos){
        return this.tienda.get(pos);
    }
    public int totalAnimales(){
        return this.tienda.size();
    }
    public void vender(Animal a){
        System.out.println("El animal " + a.getNombre()+ " con precio " + a.getPrecio() + " ha sido vendido ");
        this.tienda.remove(a);
    }
}
