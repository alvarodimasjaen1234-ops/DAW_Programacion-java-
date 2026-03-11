package Simulacro;

import com.jd.examen.*;

import java.awt.*;
import java.util.Scanner;

public class Ejercicio1 {
    public static void main(String[] args) {
        //a
       //Primero creo los cocineros
        Cocinero cocinero1= new Cocinero("Miguel");
        Cocinero cocinero2= new Cocinero("Joaquín");

        //Le tengo que pasar la ruta de de la receta
        LibroCocina libroCocina=LibroCocina.getLibro("Receta caseras");
        Receta r1= libroCocina.getReceta("Pollo asado,Ensalada mixta");
        LibroCocina libroCocina1=LibroCocina.getLibro("Comida rápida");
        Receta r2= libroCocina1.getReceta("Helado, Tarta");

        //le pongo que aprenda la receta
        cocinero1.aprenderReceta(r1);
        cocinero1.aprenderReceta(r2);


        //Le paso la ruta igual al cocinero2
        LibroCocina libroCocina2=LibroCocina.getLibro("Receta fáciles");
        Receta r3= libroCocina.getReceta("Champiñones,Lentejas,Natillas,Batido de frutas");
        LibroCocina libroCocina3=LibroCocina.getLibro("Comida rápida");
        Receta r4= libroCocina1.getReceta("Pizza");

        //le pongo que aprenda la receta
        cocinero2.aprenderReceta(r3);
        cocinero2.aprenderReceta(r4);


        //b
        //Creo al turista
        TuristaBuilder turistaBuilder= new TuristaBuilder();
        turistaBuilder.setNombre("Álvaro");
        turistaBuilder.setTieneGafas(false);
        turistaBuilder.setColorPelo(Color.BLACK);
        turistaBuilder.setTipoPelo(Turista.PELO_CORTO);
        turistaBuilder.setSexo(Turista.HOMBRE);
        //elabora los platos vacíos
        Plato plato=null;
        Plato plato1=null;
        Plato plato2=null;

        //c Muestra el menú por pantalla
        System.out.println("Restaurante Hermenegildo. ¿Qué quieres comer?");
        System.out.println("1) Ensalada mixta + Pollo con patatas + Natillas");
        System.out.println("2) Ensalada mixta + Pizza + Helado");
        System.out.println("3) Menú del día");


        try {
            cocinero1.cocinar(r1);
            cocinero1.cocinar(r2);
        }catch (Exception e){
            System.out.println(e.getMessage());
        }
















    }
}
