import bpc.daw.consola.CapaCanvas;
import bpc.daw.consola.CapaTexto;
import bpc.daw.consola.Consola;
import bpc.daw.consola.Teclado;
import com.jd.diana.Diana;

import java.awt.*;

public class ejercicio1 {
    public static void main(String[] args) {
        Consola consola = new Consola();
        CapaTexto capaTexto = consola.getCapaTexto();
        Teclado teclado = consola.getTeclado();
        teclado.setTipoCursor(Teclado.CURSOR_NULO);
        CapaCanvas capaCanvas = consola.getCapaCanvas();
        Graphics graphics = capaCanvas.getGraphics();

        int numeroDardos = 0;

        do {
            consola.getCapaTexto().println("¿Cuántos dardos deseas lanzar? (Número par y mínimo 4): ");

            try {
                numeroDardos = teclado.leerNumeroEntero();

                if (numeroDardos < 4 || numeroDardos % 2 != 0) {
                    consola.getCapaTexto().println("Error. Introduce un número par y mayor o igual que 4.");
                }

            } catch (Exception e) {
                System.out.println(e.getMessage());
            }

        } while (numeroDardos > 4 || numeroDardos % 2 != 0);

        if (numeroDardos < 4) {
            capaTexto.println("Número correcto: " + numeroDardos);
            Diana diana = new Diana(15, 20, 500);
            diana.dibujar(graphics);


        }
    }
}
