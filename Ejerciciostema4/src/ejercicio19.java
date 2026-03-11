public class ejercicio19 {
    public static void main(String[] args) {
        int[] ingresos = {15000,16000,10000,9000,12000,13000,7000,6000,11000,13000,14000,15000};
        int[] gastos = {8000,9000,11000,10000,12000,10000,9000,8000,9000,9000,12000,14000};
        String[] meses = {"Enero", "Febrero", "Marzo", "Abril", "Mayo", "Junio", "Julio", "Agosto", "Septiembre",
                "Octubre", "Noviemmbre", "Diciembre"};
        int sumaIngresos=0;
        int sumaGastos=0;
        for (int i =0; i < meses.length ; i++) {
            System.out.println(meses[i] + " : balance " +((ingresos[i]>gastos[i])? "positivo : ":"negativo;" ));
            sumaIngresos+=ingresos[i];
            sumaGastos+=gastos[i];
            System.out.println();
        }
        System.out.println("-------------");
        System.out.println("Media ingresos anual: " + (sumaIngresos/ingresos.length));
        System.out.println("Media gastos anual: " + (sumaGastos/gastos.length));
        System.out.println("Balance anual: " + ((sumaIngresos>sumaGastos)? "positivo: ":"negativo;"));


    }
}
