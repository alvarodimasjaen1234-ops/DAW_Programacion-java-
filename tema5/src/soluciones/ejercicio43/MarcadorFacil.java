package soluciones.ejercicio43;

import soluciones.ejercicio42.MarcadorBaloncesto;
import soluciones.ejercicio42.TipoCanasta;
import soluciones.ejercicio42.TipoEquipo;

public class MarcadorFacil implements MarcadorBaloncesto {
    private String nombreEquipoLocal;
    private String nombreEquipoVisitante;
    private int puntosLocal;
    private int puntosVisistante;
    public MarcadorFacil(String local, String visitante){
        this.nombreEquipoLocal = local;
        this.nombreEquipoVisitante = visitante;
        this.puntosLocal = 0;
        this.puntosVisistante = 0;
    }
    @Override
    public void añadirCanasta(TipoEquipo e, TipoCanasta t) {
        if(e.equals(TipoEquipo.LOCAL)){
            this.puntosLocal += t.getValor();
        }else{
            this.puntosVisistante += t.getValor();
        }
    }

    @Override
    public String getNombreEquipo(TipoEquipo e) {
        return e.equals(TipoEquipo.LOCAL)? this.nombreEquipoLocal: this.nombreEquipoVisitante;
    }

    @Override
    public int getPuntos(TipoEquipo e) {
        return e.equals(TipoEquipo.LOCAL)? this.puntosLocal: this.puntosVisistante;
    }
}
