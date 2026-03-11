package soluciones.ejercicio28;

public class Matricula {
    public static int siguienteNúmeroMatricula = 1;

    private int númeroMatricula;
    private String nombreAlumno;
    private String nombreAsignatura;

    //constructores
    public Matricula(String nombreAlumno, String nombreAsignatura){
        this.númeroMatricula=Matricula.siguienteNúmeroMatricula++;
        this.nombreAlumno=nombreAlumno;
        this.nombreAsignatura=nombreAsignatura;
    }

    public String getNombreAlumno(){
        return this.nombreAlumno;
    }
    public String getNombreAsignatura(){
        return this.nombreAsignatura;
    }
    public int getNúmeroMatricula(){
        return this.númeroMatricula;
    }

}
