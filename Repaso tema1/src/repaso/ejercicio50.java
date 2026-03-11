package repaso;

public class ejercicio50 {
    public static void main(String[] args) {
        String futbolista1 = "Pedro";
        String futbolista2 = "Luis";
        String futbolista3 = "Miguel";
        String futbolista4 = "Jorge";
        String futbolista5 = "Juan";
        String futbolista6 = "Manolo";
        String futbolista7 = "Pepe";

        int dedos1 = 4;
        int dedos2 = 5;
        int dedos3 = 1;
        int dedos4 = 0;
        int dedos5 = 3;
        int dedos6 = 2;
        int dedos7 = 3;

        int total = dedos1 + dedos2 + dedos3 + dedos4 + dedos5 + dedos6 + dedos7;

        total = total % 7;

        String portero = "";
        if (total == 1) {
            portero = futbolista1;
        } else if (total == 2) {
            portero = futbolista2;
        } else if (total == 3) {
            portero = futbolista3;
        } else if (total == 4) {
            portero = futbolista4;
        } else if (total == 5) {
            portero = futbolista5;
        } else if (total == 6) {
            portero = futbolista6;
        } else if (total == 0) {
            portero = futbolista7;
        }

        System.out.println("Le toca de portero a " + portero);

    }
}
