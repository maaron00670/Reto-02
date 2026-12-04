

import java.util.Scanner;

public class kaprekar {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Introduzca numeros (0 para dejar de introducir)");
        int n =sc.nextInt();

        while (n !=0)
        {
             if (eskaprekar(n))
             {
                 System.out.println("Si");
             }
             else
             {
                 System.out.println("No");
             }
             n = sc.nextInt();
        }
    }

    public static boolean eskaprekar(int n) {
        if (n == 1) {
            return true;
        }
        long cuadrado = n * n;
        for (long d = 10; d < cuadrado; d *= 10) {
            long a = cuadrado / d;
            long b = cuadrado % d;

            if (b > 0 && (a + b == n)) {
                return true;
            }
        }
        return false;
    }
}
