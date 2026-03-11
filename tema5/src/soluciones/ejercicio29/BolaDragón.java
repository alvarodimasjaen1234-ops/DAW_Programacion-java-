package soluciones.ejercicio29;

public class BolaDragón {
    private static final int MAXIMO_BOLAS=7;
    private static int siguienteBola=1;
    private int numero;

    private BolaDragón(int numero){
        this.numero=numero;
    }

    public int getNumero(){
        return this.numero;
    }
    public static BolaDragón crearBolaDragón()throws Exception{
        if (BolaDragón.siguienteBola > BolaDragón.MAXIMO_BOLAS) {
            throw new Exception("Ya se han creado 7 bolas de dragón");
        }
        return new BolaDragón(siguienteBola++);
    }

    public static void reset(){
        BolaDragón.siguienteBola = 1;
    }

}
