package ejemplo.interfaces;

public class Delfin implements Nadador,Saltador {

    @Override
    public void nadar() {
        System.out.println("El delfín está nadando");
    }

    @Override
    public void sumergirse(int profundidad) {
        System.out.println("EL delfín se sumerge " + profundidad + " metros.");
    }

    @Override
    public void saltar() {
        System.out.println("El delfín está saltando");
    }
}
