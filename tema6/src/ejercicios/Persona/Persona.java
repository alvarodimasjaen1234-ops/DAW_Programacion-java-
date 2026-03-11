package ejercicios.Persona;

public interface Persona {
    public abstract String getNombre();
    public abstract String getApellido1();
    public abstract String getApellido2();
    public default String[] getApellidos(){
        return new String[]{this.getApellido1(),this.getApellido2()};
    }
    public abstract int getEdad();
    public abstract Direccion getDireccion();
    public abstract String getTelefono();
    public abstract EstadoCivil getEstadoCivil();
    public abstract Persona getPareja();
}
