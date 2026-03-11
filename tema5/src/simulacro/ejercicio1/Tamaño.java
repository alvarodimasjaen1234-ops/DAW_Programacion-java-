package simulacro.ejercicio1;

public enum Tamaño {
    Pequeño,Mediano,Grande;

    public static Tamaño getTamaño(int alto, int ancho){
        int area=alto*ancho;
        if (area < 786432) {
            return Pequeño;
        } else if (area<=2073600 ) {
            return Mediano;
        }else {
            return  Grande;
        }
    }
}
