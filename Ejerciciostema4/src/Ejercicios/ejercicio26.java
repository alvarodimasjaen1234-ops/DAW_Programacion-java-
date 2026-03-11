package Ejercicios;

public class ejercicio26 {
    public static void main(String[] args) {
        String[][] horario={ {"Mates", "Lengua", "Ciencias", "Sociales"},
                {"Sociales", "Música", "Naturales", "EF"},
                {"Dibujo", "Inglés", "Tutoría", "Tecnología"}
        };
        for (int i = 0; i < horario.length; i++) {
            for (int j = 0; j < horario[i].length; j++) {
                System.out.print(horario[i][j] + " \t");
            }
            System.out.println();
        }
    }
}
