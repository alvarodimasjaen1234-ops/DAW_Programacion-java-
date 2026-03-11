package tema3;

import java.util.Random;

public class ejercicio5b {
    public static void main(String[] args) {
        Random random=new Random();
        boolean repetir=true;
        int num=0;
        while (repetir){
            num= random.nextInt(0,11);
            if (num!=0){
                System.out.println(num);
            }else {
                repetir=false;
            }
        }
    }
}
