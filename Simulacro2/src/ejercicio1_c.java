import com.jd.examen.*;

import java.io.FileNotFoundException;
import java.io.PrintWriter;
import java.io.Writer;
import java.util.Scanner;

public class ejercicio1_c {
    public static void main(String[] args) {
        //a
        //Primero creo los cocineros
        Cocinero miguel=new Cocinero("Miguel");
        Cocinero joaquin=new Cocinero("Joaquín");

        //Aprender receta miguel
        LibroCocina libroCocina=LibroCocina.getLibro("Recetas caseras");
        Receta polloConPatatas= libroCocina.getReceta("Pollo con patatas");
        Receta ensalada=libroCocina.getReceta("Ensalada mixta");
        LibroCocina libroCocina1=LibroCocina.getLibro("Comida rápida");
        Receta helado=libroCocina.getReceta("Helado");
        Receta tarta=libroCocina.getReceta("Tarta");
        miguel.aprenderReceta(polloConPatatas);
        miguel.aprenderReceta(ensalada);
        miguel.aprenderReceta(helado);
        miguel.aprenderReceta(tarta);



        //Aprende receta joaquín
        //Aprender receta miguel
        LibroCocina libroCocina2=LibroCocina.getLibro("Recetas fáciles");
        Receta polloConPatatas= libroCocina.getReceta("Pollo con patatas");
        Receta ensalada=libroCocina.getReceta("Ensalada mixta");
        LibroCocina libroCocina1=LibroCocina.getLibro("Comida rápida");
        Receta helado=libroCocina.getReceta("Helado");
        Receta tarta=libroCocina.getReceta("Tarta");
        miguel.aprenderReceta(polloConPatatas);
        miguel.aprenderReceta(ensalada);
        miguel.aprenderReceta(helado);
        miguel.aprenderReceta(tarta);

        //b
        TuristaBuilder turistaBuilder=new TuristaBuilder();
        turistaBuilder.setSexo(Turista.HOMBRE);
        turistaBuilder.setTieneGafas(true);




        //c
        System.out.println("Restaurante Hermenegildo Lanz.\n " +
                "1)Ensalada mixta + Pollo con patatas + Natillas" +
                "2) Ensalada mixta + Pizza + Helado" +
                "3) Menú del día ");
        int opcion=new Scanner(System.in).nextInt();

        //d
        if (opcion==1){
                try {
                    Plato plato1= miguel.cocinar(ensalada);
                    Plato plato2= miguel.cocinar(polloConPatatas);
                    Plato plato3= miguel.cocinar(natillas);
                } catch (RecetaException e) {
                    System.out.println(e.getMessage());
                }

        } else if (opcion==2) {
            try {
                Plato plato4= miguel.cocinar(ensalada);
                Plato plato5= joaquin.cocinar(pizza);
                Plato plato6= miguel.cocinar(helado);
            } catch (RecetaException e) {
                System.out.println(e.getMessage());
            }

        } else if (opcion==3) {
            //Creo el menú
            MenuDelDia menuDelDia=new MenuDelDia();
            //obtengo las recetas
            Receta receta1= menuDelDia.getPrimero();
            String nombreReceta1=receta1.getNombre();

            Receta receta2= menuDelDia.getSegundo();
            String nombreReceta2=receta2.getNombre();

            Receta receta3= menuDelDia.getPostre();
            String nombreReceta3=receta3.getNombre();

            //si el cocinero(miguel) sabe cocinar
            boolean saberCocinar1= miguel.sabeCocinar(nombreReceta1);
            boolean saberCocinar2= miguel.sabeCocinar(nombreReceta2);
            boolean saberCocinar3= miguel.sabeCocinar(nombreReceta3);

            //si el cocinero(joaquín) sabe cocinar
            boolean saberCocinar4= joaquin.sabeCocinar(nombreReceta1);
            boolean saberCocinar5= joaquin.sabeCocinar(nombreReceta2);
            boolean saberCocinar6= joaquin.sabeCocinar(nombreReceta3);

            if ((saberCocinar1 || saberCocinar4) && (saberCocinar2|| saberCocinar5) && (saberCocinar3 || saberCocinar6)){

                if (saberCocinar1==true){
                    try {
                        miguel.cocinar(receta1);
                    } catch (RecetaException e) {
                        System.out.println(e.getMessage());
                    }
                } else if (saberCocinar4==true) {
                    try {
                        joaquin.cocinar(receta1);
                    } catch (RecetaException e) {
                        System.out.println(e.getMessage());
                    }

                }
                if (saberCocinar2==true){
                    try {
                        miguel.cocinar(receta1);
                    } catch (RecetaException e) {
                        System.out.println(e.getMessage());
                    }
                } else if (saberCocinar5==true) {
                    try {
                        joaquin.cocinar(receta1);
                    } catch (RecetaException e) {
                        System.out.println(e.getMessage());
                    }

                }
                if (saberCocinar3==true){
                    try {
                        miguel.cocinar(receta1);
                    } catch (RecetaException e) {
                        System.out.println(e.getMessage());
                    }
                } else if (saberCocinar6==true) {
                    try {
                        joaquin.cocinar(receta1);
                    } catch (RecetaException e) {
                        System.out.println(e.getMessage());
                    }

                }



            } else  {
                System.out.println("Hoy no hay menú del día");

            }




        }

        //f
        try {
            PrintWriter printWriter= new PrintWriter("factura.txt");
            printWriter.println(04/11/25);
            printWriter.write("\nPrimer plato: "+platoPrimero.getNombre());
            printWriter.write("\nSegundo plato: "+platoSegundo.getNombre());
            printWriter.write("\nPostre: "+platoPostre.getNombre());
            int total = platoPrimero.getPrecio()+platoSegundo.getPrecio()+
                    platoPostre.getPrecio();
            printWriter.write("\nPrecio total: " + total);
        } catch (FileNotFoundException e) {
            System.out.println(e.getMessage());
        }

            //g

    }
}

