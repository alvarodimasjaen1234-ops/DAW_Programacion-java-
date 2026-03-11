package repaso;

public class ejercicio36 {
    public static void main(String[] args) {
        //la raíz cuadrada de 150
        double math=Math.sqrt(150);
        System.out.println(math);
        //2 elevado a 9 y se divide entre el logaritmo neperiano de 6
        double pow=Math.pow(2,9);
        double log=Math.log(pow);
        System.out.println(pow + log);
        //c
        double cos=Math.cos(0.16);
        System.out.println(cos);
        //d
        double sin=Math.sin(45);
        double radianes=Math.toRadians(sin);
        System.out.println("El seno es " + sin + "." + "De grados a radianes es" + radianes);
    }
}
