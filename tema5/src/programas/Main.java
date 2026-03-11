package programas;

public class Main {
    public static void main(String[] args) {
        Alumno a=new Alumno(1,"Juan",18,"Alhamar,5",true);
        Alumno a2=new Alumno(1,"Juan",18,"Alhamar,5",true);

        System.out.println("Número de matrícula: " + a.numeroMatricula());
        System.out.println("Nombre: " + a.nombre());
        System.out.println("Edad: " + a.edad());
        System.out.println(a);
        if(a.equals(a2)){
            System.out.println("Los dos alumnos son iguales");
        }
    }
}
