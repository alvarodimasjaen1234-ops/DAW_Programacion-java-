package soluciones.ejercicio30;

import ejemplo.interfaces.Pulpo;

import java.util.PropertyResourceBundle;

public class Altavoz {
    public static final int VOL_MAX=255;
    public static final int VOL_MIN=0;
    private int volumen;

    public  void Altavoz(){
        this.volumen=0;
    }
    public void ponerVolumenMaximo(){
        this.volumen=VOL_MAX;
    }
    public void setVolumen(int v){
        if (v>VOL_MAX || v<VOL_MIN) {
            throw new IllegalArgumentException("El volumen es incorrecto");
        }
        this.volumen=v;
    }
    public int getVolumen(){
        return this.volumen;
    }
    public String toString(){
        String resultado="";

        int x=(int) Math.round((double) this.volumen * 10 /                 VOL_MAX);

        for (int i = 0; i < x; i++) {
            resultado+="*";
        }

        for (int i = 0; i<(10-x); i++) {
            resultado+="-";
        }

        return "[" + this.volumen + "] " + resultado;
    }
}
