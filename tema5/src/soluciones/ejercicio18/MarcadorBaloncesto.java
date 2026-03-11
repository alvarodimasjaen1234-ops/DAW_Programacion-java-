package soluciones.ejercicio18;

import java.time.LocalDate;

public class MarcadorBaloncesto {
    private String nombreLocal;
    private String nombreVisitante;
    private int puntosLocal;
    private int puntosVisitante;
    private LocalDate fecha;

    public MarcadorBaloncesto(String nL, String nV){
        this(nL, 0, nV, 0,LocalDate.now());
    }
    public MarcadorBaloncesto(String nL, String nV, LocalDate f){
        this(nL,0,nV,0,f);
    }
    public MarcadorBaloncesto(String nL, int pL,String nV, int pV,LocalDate fecha){
        this.nombreLocal =  nL;
        this.puntosLocal = pL;
        this.nombreVisitante = nV;
        this.puntosVisitante = pV;
        this.fecha = fecha;
    }
    public void añadirCanasta(char equipo, int puntos)throws IllegalArgumentException{
        if (equipo != 'L' && equipo != 'V') {
            throw new IllegalArgumentException("El equipo debe ser 'L' o 'V' ");
        }
        if (puntos < 1 || puntos > 3) {
            throw new IllegalArgumentException("Los putnos deben ser 1,2 o 3");
        }

        if(puntos>=1 && puntos<=3) {
            if(equipo=='L'){
                this.puntosLocal+=puntos;
            }else if(equipo=='V'){
                this.puntosVisitante+=puntos;
            }
        }
    }
    public void reset(){
        this.puntosVisitante = 0;
        this.puntosLocal = 0;
    }

    //métodos de instancia
    public int getPuntosLocal(){
        return this.puntosLocal;
    }
    public int getPuntosVisitante(){
        return this.puntosVisitante;
    }
    public boolean ganaLocal(){
        if (this.puntosLocal > this.puntosVisitante) {
            return true;
        }else {
            return false;
        }
    }
    public boolean ganaVisitante(){
        return this.puntosVisitante > this.puntosLocal;
    }
    public boolean hayEmpate(){
        return this.puntosLocal==this.puntosVisitante;
    }

    public String getNombreLocal(){
        return this.nombreLocal;
    }
    public String getNombreVisitante(){
        return this.nombreVisitante;
    }

    public LocalDate getFecha(){
        return this.fecha;
    }

}
