package alquiler;

public class Vehiculo {
    private String matrícula;
    private double precioPorDia;

    public Vehiculo(String m,double pr){
        this.matrícula=m;
        this.precioPorDia=pr;
    }

    public double calcularAlquiler(int dias){
        return this.precioPorDia * dias;
    }
}
