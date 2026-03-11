package soluciones.ejercicio33;

import java.util.ArrayList;
import java.util.List;

public class Notas {
    private List<Double> notas;

    public Notas(){
        this.notas=new ArrayList<>();
    }

    public void añadirNota(double n){
        this.notas.add(n);
    }

    public int getTotalNotas(){
        return this.notas.size();
    }

    public double calcularNotaMedia(){
        if (notas.isEmpty() || getTotalNotas() == 0) {
            throw new IllegalArgumentException("No hay notas para calcular la media");
        }

        double suma=0;

        for (int i = 0; i < notas.size(); i++) {
            suma=suma + notas.get(i);
        }

        double media=suma/notas.size();
        return media;
    }

    public double calcularNotaMaxima(){
        if (notas.isEmpty() || getTotalNotas() == 0) {
            throw new IllegalStateException("No hay notas para calcular la nota máxima");
        }

        double max=notas.get(0);

        for (int i = 1; i < notas.size() ; i++) {
            if (notas.get(i) > max) {
                max = notas.get(i);
            }
        }
        return max;
    }
}
