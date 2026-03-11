package repaso;

public class variables1 {
    public static void main (String[] args){
        String dia_semana= "Viernes";
        String numero= "26";
        String mes="Mayo";
        String curso="1º";
        String modulo="programacion de aplicaciones web";
        String centro="IES HLanz";
        String ciudad="Granada";
        String hora="20:30";
        //En la siguiente linea estan impresas todas las variables que he creado con sting para que sutituyan al texto
        System.out.println("El " + (dia_semana) + " día " + (numero) + " de " + (mes) +  " tendrá lugar la reunión de evaluación del " +  (curso) + " curso de " + (modulo) +
                "en el " + (centro) +  " "+ (ciudad) + " Los profesores calificarán al alumnado y se prevé que a las" + (hora) + "horas las notas estén publicadas" +
                "en el tablón de anuncios del centro.");
    }
}
