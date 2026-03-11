package ejemplo.interfaces;

public class Pulpo implements Nadador{

    @Override
    public void nadar() {
        System.out.println("El pulpo está nadando");
    }

    @Override
    public void sumergirse(int profundidad) {
        System.out.println("El pulpo se sumerge " + profundidad + " metros.");
    }
}
