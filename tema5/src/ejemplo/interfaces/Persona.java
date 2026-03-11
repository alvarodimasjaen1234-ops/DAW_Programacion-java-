package ejemplo.interfaces;

public class Persona implements Nadador, Saltador{
    @Override
    public void nadar() {
        System.out.println("La persona está nadando");
    }

    @Override
    public void sumergirse(int profundidad) {
        System.out.println("La persona se sumerge " + profundidad + " metros.");
    }

    @Override
    public void saltar() {
        System.out.println("La persona está saltando");
    }
}
