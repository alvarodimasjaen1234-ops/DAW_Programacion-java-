package soluciones.ejercicio31;

import soluciones.ejercicio30.Altavoz;

public class EquipoMusica {
    private Altavoz[] altavoces;

    public EquipoMusica(int numeroAltavoces){
        this.altavoces=new Altavoz[numeroAltavoces];
    }

    public Altavoz getAltavoz(int posición){
        for (int i = 0; i < altavoces.length; i++) {
            this.altavoces[i]=new Altavoz();
        }
        return this.altavoces[posición];
    }

    public void setVolumen(int numeroAltavoz, int volumen){
        this.altavoces[numeroAltavoz].setVolumen(volumen);
    }
}
