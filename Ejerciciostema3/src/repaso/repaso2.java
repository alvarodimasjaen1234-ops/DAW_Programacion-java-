package repaso;

import java.util.Scanner;

public class repaso2 {
    public static void main(String[] args) {
        System.out.println("Introduce el número de aciertos");
        int aciertos=new Scanner(System.in).nextInt();
        int premio=switch (aciertos){
            case 7->100;
            case 8->200;
            case 9->300;
            case 10->400;
            default -> 0;
        };
        System.out.println(premio);
    }
}
