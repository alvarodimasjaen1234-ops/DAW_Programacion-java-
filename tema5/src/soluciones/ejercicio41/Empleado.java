package soluciones.ejercicio41;

import java.util.ArrayList;
import java.util.List;

public record Empleado(String nombre, List<Empleado> subordinados) {
    public Empleado(String nombre){
        this("Juan", new ArrayList<>());
    }

    public void mostrarSubordinados(){
        System.out.println(this.nombre);

    }

    public void mostrarSubordinados(int tabs){
        subordinados.size();
    }
}
