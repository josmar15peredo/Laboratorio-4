public class Primo {
    public static void main(String[] args) {
        int num = 7;
        boolean esPrimo = true;

        for(int i = 2; i < num; i++) {
            if(num % i == 0) {
                esPrimo = false;
                break;
            }
        }




        

        if(esPrimo) {
            System.out.println("Es primo");
        } else {
            System.out.println("No es primo");
        }
    }
}