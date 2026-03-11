package Ejercicios;

public class ejercicio18 {
    public static void main(String[] args) {
        int [] pepe={9,5,4,3};
        int [] ana={4,8,6,5};
        int [] juan={2,5,10,2};
        int [] roberta={10,10,10,9};
        String [] nombres={"Pepe","Ana","Juan","Roberta"};
        int suma=0;
        System.out.println("Alumno" + nombres[0] + ":");

        for (int i =0; i < pepe.length ; i++) {
            suma+=pepe[i];
        }
        System.out.println("La nota media " + (1.0*suma/ pepe.length));
    }
}
