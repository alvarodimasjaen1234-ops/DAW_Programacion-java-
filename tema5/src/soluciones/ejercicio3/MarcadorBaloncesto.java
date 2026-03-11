package tema5.ejercicio3;

import java.time.LocalDate;

public class MarcadorBaloncesto {
    public String nombreLocal;
    public String nombreVisitante;
    public int puntosLocal;
    public int puntosVisitante;
    public LocalDate fecha;
    public MarcadorBaloncesto(String nL, String nV){
        this(nL, 0, nV, 0,LocalDate.now());;
    }
    public MarcadorBaloncesto(String nL, String nV, LocalDate f){
        this(nL,0,nV,0,f);
    }
    public MarcadorBaloncesto(String nL, int pL,String nV, int pV,LocalDate fecha){
        this.nombreLocal =  nL;
        this.nombreVisitante = nV;
        this.puntosLocal=pL;
        this.puntosVisitante = pV;
        this.fecha = fecha;
    }

}
