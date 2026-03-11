package soluciones.ejercicio43;

public interface MarcadorBaloncesto {
    public void añadirCanasta(TipoEquipo e, TipoCanasta t);
    public String getNombreEquipo(TipoEquipo e);
    public int getPuntos(TipoEquipo e);
    default String getMarcador(){
        return this.getNombreEquipo(TipoEquipo.LOCAL) + " " + this.getPuntos(TipoEquipo.LOCAL) + "-" + this.getNombreEquipo(TipoEquipo.VISITANTE) + " " + this.getPuntos(TipoEquipo.VISITANTE);
    }
}
