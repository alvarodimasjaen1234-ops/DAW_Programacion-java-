package InstanceOf;

public class Perro extends Animal {
    public Perro(String nombre,int precio){
        super(nombre,precio);
    }
    public void ladrar(){
        System.out.println("EL perro" + this.getNombre() + "está ladrando");
    }

}
