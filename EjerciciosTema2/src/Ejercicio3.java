import bpc.daw.mario.*;

public class Ejercicio3 {
    public static void main(String[] args){
      Seta seta = new Seta(600,600);
      Mario mario1 = new Mario(100,300);
      Cañon c1 = new Cañon(500,500);
      Planta p1 = new Planta(400,800);

      //Métodos procedimiento(void)
      seta.andarHacia(0,0);
      mario1.saltar();
      c1.disparar(400,400);
      p1.comer(true);

      //métodos que devuelven una información
        double distancia = mario1.getDistanciaOrigen();
        System.out.println("La distancia al origen de mario es: " + distancia);
        //pido a mario la coordenada x
        int coordenadaX = mario1.getX();
        //pido a mario la coordenada y
        int coordenadaY = mario1.getY();
        System.out.println("Las coordenadas de mario son: " + coordenadaX + "," + coordenadaY);
    }
}
