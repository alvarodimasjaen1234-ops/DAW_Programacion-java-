package simulacro.ejercicio2;

public interface Tablero {
    public abstract int getNumeroFilas();
    public abstract int getNumeroColumnas();
    public abstract TipoTablero getTipo();
    public abstract Celula getCelula(int fila,int columna);
    public abstract void ponerCelulaViva(int fila, int columna);
    public abstract void ponerCelulaMuerta(int fila,int columna);

    public default int getTotalCasillas(){
        return this.getNumeroColumnas()*this.getNumeroFilas();
    }
//    public default ConjuntoCelulas getVecindario(Celula c){
//        List<Celula> vecinos = new ArrayList<>();
//        int fil = c.fila();
//        int col = c.columna();
//        for(int i= fil-1; i<fil+2; i++){
//            for(int j=col-1; j<col+2; j++){
//                if(i>=0 && i<this.getNumeroFilas() &&
//                        j>=0 && j<this.getNumeroColumnas()
//                        && (i!=c.fila() || j!=c.columna())){
//                    vecinos.add(this.getCelula(i,j));
//                }
//            }
//        }
//        return new ConjuntoCelulas(vecinos);
//    }

}
