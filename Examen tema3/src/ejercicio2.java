import java.io.*;

public class ejercicio2 {
    public static void main(String[] args) {
        FileReader fr = null;
        try {
            fr = new FileReader("matriculas.txt");
        } catch (FileNotFoundException e) {
            System.out.println(e.getMessage());
        }
        BufferedReader br = new BufferedReader(fr);

        FileWriter fw = null;
        try {
            fw = new FileWriter("matriculascorregidas.txt");
        } catch (IOException e) {
            System.out.println(e.getMessage());
        }
        PrintWriter pw = new PrintWriter(fw);

        String linea = null;
        try {
            linea = br.readLine();
        } catch (IOException e) {
            System.out.println(e.getMessage());
        }
        int contador = 0;

        while (linea != null)
        {
            boolean correcta = true;

            if (linea.length() != 7)
            {
                correcta = false;
            }

            for (int i = 0; i < 4 && correcta; i++)
            {
                if (linea.charAt(i) < '0' || linea.charAt(i) > '9')
                {
                    correcta = false;
                }
            }

            for (int i = 4; i < 7 && correcta; i++)
            {
                if (linea.charAt(i) < 'A' || linea.charAt(i) > 'Z')
                {
                    correcta = false;
                }
            }

            if (correcta == true)
            {
                pw.println(linea);
                contador = contador + 1;
            }

            try {
                linea = br.readLine();
            } catch (IOException e) {
                System.out.println(e.getMessage());
            }
        }

       // br.close();
        pw.close();

        System.out.println("Matriculas correctas: " + contador);
    }
}
