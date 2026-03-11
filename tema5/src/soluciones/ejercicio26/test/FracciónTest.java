package soluciones.ejercicio26.test;

import org.junit.Test;
import soluciones.ejercicio26.Fracción;

import static org.junit.Assert.*;

public class FracciónTest {
    @Test
    public void test1(){
        Fracción fracción1=new Fracción(1,2);
        Fracción fracción2=new Fracción(3,4);
        Fracción resultado=Fracción.sumar(fracción1,fracción2);
        resultado.getNumerador();
        resultado.getDenominador();

        Fracción fracción3=new Fracción(2,5);
        Fracción fracción4=new Fracción(3,7);
        Fracción resultado2=Fracción.sumar(fracción1,fracción2);
        resultado.getNumerador();
        resultado.getDenominador();

        Fracción fracción5=new Fracción(1,2);
        Fracción fracción6=new Fracción(4,3);
        Fracción resultado3=Fracción.dividir(fracción1,fracción2);
        resultado.getNumerador();
        resultado.getDenominador();

        Fracción fracción7=new Fracción(1,2);
        Fracción fracción8=new Fracción(3,7);
        Fracción fracción9=new Fracción(8,5);
        Fracción resultado4=Fracción.sumar(fracción8,fracción9);
        Fracción resultadoFinal=Fracción.multiplicar(fracción7,resultado4);
        resultado.getNumerador();
        resultado.getDenominador();

    }

}