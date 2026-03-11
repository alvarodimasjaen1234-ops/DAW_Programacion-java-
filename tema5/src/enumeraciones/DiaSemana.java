package enumeraciones;

public enum DiaSemana {
    LUNES, MARTES, MIÉRCOLES, JUEVES, VIERNES, SÁBADO, DOMINGO;

    public boolean esFinde(){
        return this.ordinal()>=5;
    }
}
