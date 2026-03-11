package Ejercicios;

public class ejercicio21 {
    public static void main(String[] args) {
        int[] numeros= new int[5000];
        for (int i =1; i <5000 ; i+=2) {
            numeros[i]=1;
        }
        for (int i: numeros){
            System.out.println(i + " ");
        }
    }
}
