package alquiler;

public class Coche extends Vehiculo{
    private boolean esElectrico;
    public Coche(String m, double pr,boolean esElectrico) {
        super(m, pr);
    }
    @Override
    public double calcularAlquiler(int dias){
        double precioNormal= super.calcularAlquiler(dias);
        if (this.esElectrico) {
            return precioNormal -5;
        }else {
            return precioNormal;
        }
    }
}
