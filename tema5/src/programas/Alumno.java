package programas;

public record Alumno(int numeroMatricula, String nombre, int edad, String direccion, boolean repetidor) {
    public Alumno{
        if (edad <= 0) {
            throw new IllegalArgumentException("La edad debe ser positiva.");
        }
    }
    public Alumno(int nm,String n, int e,String d){
        this(nm,n,e,d,false);
    }
    public boolean esMenorEdad(){
        return this.edad<=18;
    }
}
