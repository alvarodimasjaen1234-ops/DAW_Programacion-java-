import com.bpc.cartalib.Carta;
import com.bpc.cartalib.GeneradorBaraja;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class ejercicio1 {
    public static void main(String[] args) {
        GeneradorBaraja generadorBaraja=new GeneradorBaraja();
        generadorBaraja.setNumeroInicial(1);
        generadorBaraja.setNumeroFinal(12);
        int[]excluidos={8,9};
        generadorBaraja.setNumerosExcluidos(excluidos);
        char[] palos={'O','E','B','C'};
        generadorBaraja.generarBaraja();
        List<Carta> aleatorio=new ArrayList<>();
        Collections.shuffle(aleatorio);

        System.out.println("Ronda 1");


    }
}
