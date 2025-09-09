import java.util.Random;
public class Main {
    public static void main(String[] args) {
        Random ale = new Random();
        int n3 = 0, i, j = 0;
        for (i = 1; i <= 100; i++) {
            n3 = ale.nextInt((100 - 1) + 1) + 1;
            System.out.println(n3);
            j = n3 + j;

        }
        System.out.println("la suma de los numeros es " +j);
        //generar 100 numeros aleatorios entre el 1 y 200 y cuento es la suma de los pares y de los impares
        Random al = new Random();
        int n4, m, pares = 0, impares = 0;
        for (m = 1; m <= 100; m++) {
            n4 = al.nextInt((200 - 1) + 1) + 1;
        System.out.println(n4);

            if (n4 % 2 == 0) {
                pares = n4 + pares;
            } else if (n4 % 2 == 1) {
                impares = n4 + impares;
            }

        }

        System.out.println("la suma de los impares es: " + impares);

        System.out.println("la suma de los pares es: " + pares);

    }
}