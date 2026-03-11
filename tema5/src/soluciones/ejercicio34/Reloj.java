package soluciones.ejercicio34;

import java.time.LocalTime;

public class Reloj {
    private LocalTime hora;

    public Reloj(LocalTime h){
       this.hora=h;
    }

    public Reloj(){
        this.hora=LocalTime.now();
    }

    public LocalTime getHora(){
        return this.hora;
    }

//    public void añadir(int segundos){
//        this.hora=LocalTime.
//    }
//
//    public boolean esNoche(){
//        if (LocalTime.of(20,0) || LocalTime.of(8,00))
//    }
//
//    public void esperar(){
//
//    }
//
//    public String toString(){
//
//    }
}
