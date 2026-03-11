package InstanceOf;

public class Roedor extends Animal{
    public Roedor(String nombre, int precio){
        super(nombre, precio);
    }
    public void roer(){
        System.out.println("EL roedor" + this.getNombre() + "está roiendo");
    }

}
