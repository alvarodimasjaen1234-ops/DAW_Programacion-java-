package repaso;

import java.util.Scanner;

public class repaso {
    public static void main(String[] args) {
        System.out.println("Introduce el primero operando");
        int a = new Scanner(System.in).nextInt();
        System.out.println("Introduce el segundo operando");
        int b = new Scanner(System.in).nextInt();
        System.out.println("Introduce la operación a realizar s(suma), r(resta), d(división)");
        char operador=new Scanner(System.in).nextLine().charAt(0);
        switch (operador){
            case 's', 'S'->{
                int suma= a+b;
                System.out.println("La suma es: " + suma);
            }

            case  'r', 'R'->{
                int resta=a-b;
                System.out.println("La resta es: " + resta);
            }

            case 'd', 'D'->{
                if (b==0){
                    System.out.println("No se puede dividir por 0");
                }else {
                    int division= a/b;
                    System.out.println("La división vale: " + division);

                }
            }
            default->{
                System.out.println("Operación no reconocida");

            }
        }
    }
}