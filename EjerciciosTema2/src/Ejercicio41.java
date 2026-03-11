public class Ejercicio41 {
    public static void main(String[] args) {
       //Creo dos double, el exponente  y luego los multiplico
       double num1=0.38;
       double numm2= 4.93;
       double exponente= -0.36;
       double total=num1*numm2;
       double resultadoTotal= Math.pow(total,exponente);
       System.out.println("El resultado de la operación (0.38*4.93)-0.36 es: " + total);

        //Usamos Math.round para redondear
        long resultadoRedondeado= Math.round(resultadoTotal);
        System.out.println("El resultado redondeado a un número entero es: " + resultadoRedondeado);
    }
}
