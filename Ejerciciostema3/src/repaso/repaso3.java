package repaso;

import java.util.Scanner;

public class repaso3 {
    public static void main(String[] args) {
        System.out.println("Introduce el primer operando");
        int a=new Scanner(System.in).nextInt();
        System.out.println("Introduce el segundo operando");
        int b=new Scanner(System.in).nextInt();
        System.out.println("Introduce la operación s(sumar), r(restar),d(dividir)");
        char operador=new Scanner(System.in).nextLine().charAt(0);
        int operacion =switch (operador){
            case 's'->a+b;
            case 'r'->a-b;
            case 'd'->{
                int division=-1;
                if (b!=0){
                    division=a/b;
                }
                yield division;
            }
            default -> 0;
        };
        System.out.println("La operacion vale: " + operacion);
    }
}
