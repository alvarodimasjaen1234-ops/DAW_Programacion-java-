import java.util.Scanner;

public class Ejercicio37 {
    public static void main(String[] args) {
        System.out.println("Dime un número");
        String num=new Scanner(System.in).nextLine();
        int num2=Integer.parseInt(num);
        String bin= Integer.toBinaryString(num2);
        int num3=Integer.parseInt(num);
        String hexa= Integer.toHexString(num2);
        System.out.println("El número es: "  + bin + " binario " + hexa + " hexadecimal " );
    }
}
