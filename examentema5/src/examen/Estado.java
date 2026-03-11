package examen;

public enum Estado {
    ENCENDIDA_OK,ENCENDIDA_AVERIADA,APAGADA;

    public boolean  estaEncendido(){
        return this==ENCENDIDA_OK;
    }
}
