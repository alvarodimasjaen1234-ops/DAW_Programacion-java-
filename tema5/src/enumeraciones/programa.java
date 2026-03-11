package enumeraciones;

public class programa {
    public static void main(String[] args) {
        DiaSemana diaSemana=DiaSemana.SÁBADO;
        if (diaSemana.esFinde()){
            System.out.println("Es fin de semana");
        }else {
            System.out.println("No es fin de semana");
        }
        DiaSemana[] dias= DiaSemana.values();
        for (DiaSemana d: dias){
            System.out.println(d);
        }
    }
}
