package ejercicios;

public class Ejercicio33 {
        public static void main(String[] args) {
            // Datos proporcionados
            int totalAlumnos = 26;
            double porcentajeAprobados = 66.0 / 100.0;
            double porcentajeSuspendidos = 19.5 / 100.0;

            // Cálculos
            int aprobados = (int) (totalAlumnos * porcentajeAprobados);
            int suspendidos = (int) (totalAlumnos * porcentajeSuspendidos);
            int noPresentados = totalAlumnos - aprobados - suspendidos;

            // Mostrar resultados
            System.out.println("Alumnos aprobados: " + aprobados);
            System.out.println("Alumnos suspendidos: " + suspendidos);
            System.out.println("Alumnos no presentados: " + noPresentados);
        }
    }
