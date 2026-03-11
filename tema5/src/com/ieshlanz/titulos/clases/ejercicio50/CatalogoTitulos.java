package com.ieshlanz.titulos.clases.ejercicio50;

import java.util.List;

public interface CatalogoTitulos {
    public abstract List<Titulo> getTitulos();
    public abstract boolean guardar();
    public abstract boolean añadirTitulo(String dni, String nombre, String estudio, Estado estado);

//    default Titulo getTitulo(String dni){
//        return
//    }
}
