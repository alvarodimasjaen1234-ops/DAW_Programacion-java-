import bpc.daw.objetos.MarcadorBaloncesto;

public class Ejercicio12 {
    public static void main(String[] args){
    MarcadorBaloncesto m1 = new MarcadorBaloncesto("Estudiantes", "CB Granada");
    m1.anotarCanasta('L',2);
    m1.anotarCanasta('V',3);
    m1.anotarCanasta('L',2);
    m1.anotarCanasta('V',2);
    m1.anotarCanasta('V',3);
    m1.anotarCanasta('L',1);
    m1.anotarCanasta('L',1);
    m1.anotarCanasta('V',2);

    System.out.println("Las siguientes canastas son " + m1.toString());
    System.out.println("El nombre del equipo que va ganando es " + m1.getNombreEquipoGanador());
    System.out.println("El nombre del equipo que va perdiendo es " + m1.getNombreEquipoPerdedor());







    }
}
