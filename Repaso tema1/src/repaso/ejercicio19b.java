package repaso;

public class ejercicio19b {
    public static void main(String[] args) {
        final double SUELDO = 200;
        final double EXTRA = 15;
        final int NUM_ALUMNOS = 30;
        //final int HORAS_MES = 30; no sirve para nada el dato
        final double PRECIO_MES = 100;

        double sueldoAlumno = 0;
        double gananciaAcademia = 0;

        sueldoAlumno = SUELDO + EXTRA*NUM_ALUMNOS;
        gananciaAcademia = NUM_ALUMNOS * PRECIO_MES - sueldoAlumno;

        System.out.println("Dinero que gana el estudiante al mes: " + sueldoAlumno);
    }
}
