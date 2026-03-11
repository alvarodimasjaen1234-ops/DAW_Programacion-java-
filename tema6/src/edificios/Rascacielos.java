package edificios;

public class Rascacielos extends Edificio{
    private int altura;
    public Rascacielos(String d, int np){
        super(d, np);
        this.altura = 10 + 3*this.getNumeroPlantas();
    }
    public int getAltura(){
        return this.altura;
    }
}
