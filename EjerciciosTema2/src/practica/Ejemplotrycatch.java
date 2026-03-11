package practica;

import bpc.daw.ascensor.Ascensor;
import bpc.daw.ascensor.Persona;
import bpc.daw.ascensor.PesoMaximoException;
import bpc.daw.ascensor.PlantaIncorrectaException;

public class Ejemplotrycatch {
    public static void main(String[] args){
        Ascensor a = new Ascensor(-2,6,400);
        Persona p1 = new Persona("Miguel",89);
        Persona p2 = new Persona("Marta",70);
        Persona p3 = new Persona("Pedro",60);


        try{
        a.añadir(p1);
        a.añadir(p2);
        a.añadir(p3);
        a.mover(20);
    }catch(PlantaIncorrectaException e) {
            System.out.println("Peso máximo excedido");
        }catch(PesoMaximoException e){
            System.out.println("Plata incorrecta");
        }
        System.out.println("Fin del programa");
    }
}
