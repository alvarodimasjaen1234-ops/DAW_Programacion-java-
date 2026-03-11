package soluciones.ejercicio40;

public record DepositoAguaInmutable(int capacidadActual, int capacidadMaxima) {
    public DepositoAguaInmutable{
        if (capacidadActual < 0 || capacidadMaxima < 0) {
            throw new IllegalArgumentException("El valor tiene que ser positivo");
        }
        if (capacidadActual > capacidadMaxima) {
            throw new IllegalArgumentException("La capacidad actual no puede ser mayor a la capacidad máxima");
        }
    }

    public DepositoAguaInmutable(int capacidadMaxima){
        this(0,capacidadMaxima);
    }

    public DepositoAguaInmutable añadirLitro(){
        return new DepositoAguaInmutable(this.capacidadActual +1, this.capacidadMaxima);
    }

    public DepositoAguaInmutable retirarLitro(){
        return new DepositoAguaInmutable(this.capacidadActual-1,this.capacidadMaxima);
    }

    public int getPorcentaje(){
        if (capacidadMaxima == 0) {
            return 0;
        }

        return (capacidadActual * 100 / capacidadMaxima);
    }
}
