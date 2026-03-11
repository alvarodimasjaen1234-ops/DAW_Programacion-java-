package simulacro.ejercicio2;

import javax.swing.plaf.PanelUI;
import java.util.List;

public record ConjuntoCelulas(List<Celula> vecinos) {
    public int contarCelulasVivas(){
        int total=0;
        for (Celula c:vecinos){
            if (c.estado() == Estado.VIVO) {
                total++;
            }
        }
        return total;
    }
    public int contarCelulasMuertas(){
        return this.vecinos.size()-this.contarCelulasVivas();
    }
}
