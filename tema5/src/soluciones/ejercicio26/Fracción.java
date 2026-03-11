package soluciones.ejercicio26;

public class Fracción {
    //variables de instancia
    private int numerador;
    private int denominador;

    public Fracción(int numerador, int denominador){
     this.numerador=numerador;
     this.denominador=denominador;
    }

    public int getNumerador(){
        return this.numerador;
    }

    public int getDenominador(){
        return this.denominador;
    }

    public double getValorReal(){
        return (double) this.numerador/this.denominador;
    }

    public Fracción getInversa(){
        return new Fracción(this.denominador,this.numerador);
    }

    public static Fracción sumar(Fracción a, Fracción b){
        int nuevoNumerador=(a.getNumerador()* b.getDenominador()) + (b.getNumerador()+a.getDenominador());
        int nuevoDenominador=(a.getDenominador()*b.getDenominador());
        return new Fracción(nuevoNumerador,nuevoDenominador);
    }

    public static Fracción multiplicar(Fracción a,Fracción b){
        int nuevoNumerador=(a.getNumerador()*b.getNumerador());
        int nuevoDenominador=(b.getDenominador()* a.getDenominador());
        return  new Fracción(nuevoNumerador,nuevoDenominador);
    }

    public static Fracción dividir(Fracción a,Fracción b){
        int nuevoNumerador=(a.getNumerador()* b.getDenominador());
        int nuevoDenominador=(a.getDenominador()* b.getNumerador());
        return new Fracción(nuevoNumerador,nuevoDenominador);
    }
}
