package simulacro.ejercicio2;

public record Celula(int fila, int columna, Estado estado) {
    public Celula{
        if (fila < 0 || columna < 0) {
            throw new IllegalArgumentException("Tienen que ser positivas");
        }
    }
}
