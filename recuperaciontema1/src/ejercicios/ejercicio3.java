package ejercicios;

import java.util.Scanner;

public class ejercicio3 {
    public static void main(String[] args) {
        //variables
        int capacidadCubo;
        int numCubos;
        int capacidadOtroCubo;

        //lre pregunto al usuario
        System.out.println("Dime la capacidad de un cubo de agua (en litros)");
        capacidadCubo=new Scanner(System.in).nextInt();
        System.out.println("Dime el número de cubos que hacen falta para vaciar una piscina");
        numCubos=new Scanner(System.in).nextInt();
        System.out.println("Dime la capacidad de otro cubo de agua");
        capacidadOtroCubo=new Scanner(System.in).nextInt();

        int cubosVaciar=capacidadCubo*numCubos/capacidadOtroCubo;

        if (cubosVaciar > capacidadOtroCubo) {
            System.out.println("Hacen falta " + cubosVaciar + " cubos para vaciar la piscina ");
        }

    }
}
