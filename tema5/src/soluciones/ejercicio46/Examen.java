package soluciones.ejercicio46;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class Examen {
    private Map<String, Double> notas;

    public Examen(){
        this.notas=new HashMap<>();
    }

    public void añadirNota(String alumno, double nota){
        if (nota>10 || nota <0) {
            throw new IllegalArgumentException("Nota incorrecta");
        }
        this.notas.put(alumno,nota);
    }

    public double getNota(String alumno){
        Double nota=this.notas.get(alumno);
        if (nota==null) {
            throw new IllegalArgumentException("No existe el alumno");
        }
        return nota;
    }

    public double getNotaMedia(){
        if (this.notas.isEmpty()) {
            throw new IllegalArgumentException("No hay alumnos");
        }
        double suma=0;
        for (String alumno: this.notas.keySet()){
            suma+=this.notas.get(alumno);
        }
        return suma/this.notas.size();
    }

    public boolean mediaAprobado(){
        return this.getNotaMedia()>=5;
    }
    public List<String> getAprobados(){
        List<String> aprobados =new ArrayList<>();
        for (String alumno: this.notas.keySet()) {
            if (this.notas.get(alumno) >= 5) {
                aprobados.add(alumno);
            }
        }
        return aprobados;
    }
}
