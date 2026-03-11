package ejercicios;

public class Ejercicio9 {
        public static void main(String[] args){
            String dia_semana="viernes";
            String dia="20";
            String mes="junio";
            String curso="1º de Eso";
            String modulo="programación de aplicaciones web";
            String centro="IES Lanz";
            String ciudad="Granada";
            String hora="13:45";
            //Primero he creado las variables para añadirlas a la impresion
            System.out.println("El " + (dia_semana) + " dia " + (dia) + " de " + (mes) +   " tendrá lugar la reunión de evaluación del " + (curso) +  " curso de " + (modulo) +
                    "en el " + (centro) + " "+ (ciudad)  +  " Los profesores calificarán al alumnado y se prevé que a las " + (hora) + " horas las notas estén publicadas" +
                    "en el tablón de anuncios del centro.");
        }
}
