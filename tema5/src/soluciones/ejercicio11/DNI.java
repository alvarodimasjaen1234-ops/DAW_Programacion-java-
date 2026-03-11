package soluciones.ejercicio11;

public class DNI {
    public int numero;
    public char letra;
    public DNI(int numero, char letra){
        this.numero = numero;
        this.letra = letra;
    }
    public DNI(String dni){
        //this.numero = Integer.parseInt(dni.substring(0,dni.length()-1));
        //this.letra = dni.charAt(dni.length()-1);
        this(Integer.parseInt(dni.substring(0,dni.length()-1)),dni.charAt(dni.length()-1));
    }
}
