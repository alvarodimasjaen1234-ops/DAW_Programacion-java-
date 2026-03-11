package ejercicios.Persona;

public class ImplementacionPersona  implements  Persona{
    private String nombre;
    private String apellido1;
    private String apellido2;
    private int edad;
    private Direccion direccion;
    private String telefono;
    private EstadoCivil estadoCivil;
    private Persona pareja;
    public ImplementacionPersona(String nombre, String apellido1, String apellido2, int edad, String calle,
                                 String ciudad, String pais, String telefono, EstadoCivil estadocivil, Persona pareja){
        this.nombre = nombre;
        this.apellido1 = apellido1;
        this.apellido2 = apellido2;
        this.edad = edad;
        this.direccion = new Direccion(calle,ciudad,pais);
        this.telefono = telefono;
        this.estadoCivil = estadocivil;
        this.pareja = pareja;
        if(pareja!=null){
            ((ImplementacionPersona)pareja).pareja = this;
            ((ImplementacionPersona)pareja).estadoCivil = EstadoCivil.CASADO;
        }
        if(!this.comprobarEdad()){
            throw new IllegalArgumentException("Edad incorrecta");
        }
        if(!this.comprobarEstadoCivil()){
            throw new IllegalArgumentException("Estado civil incorrecto");
        }
    }
    private boolean comprobarEdad(){
        return this.edad>=0;
    }
    private boolean comprobarEstadoCivil(){
        return !((this.pareja!=null && this.estadoCivil.equals(EstadoCivil.SOLTERO)) ||
                (this.pareja==null && this.estadoCivil.equals(EstadoCivil.CASADO)));
    }

    @Override
    public String getNombre() {
        return this.nombre;
    }

    @Override
    public String getApellido1() {
        return this.apellido1;
    }

    @Override
    public String getApellido2() {
        return this.apellido2;
    }

    @Override
    public int getEdad() {
        return this.edad;
    }

    @Override
    public Direccion getDireccion() {
        return this.direccion;
    }

    @Override
    public String getTelefono() {
        return this.telefono;
    }

    @Override
    public EstadoCivil getEstadoCivil() {
        return this.estadoCivil;
    }

    @Override
    public Persona getPareja() {
        return this.pareja;
    }
}
