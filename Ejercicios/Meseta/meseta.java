import java.util.Random;
import java.util.Scanner;

public class meseta {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Random rand = new Random();

        int num = sc.nextInt();
        int [][] mes = new int[num][num];

        for (int i = 0; i < num ; i++)
        {
            for (int j = 0; j< num; j++)
            {
                mes[i][j] = rand.nextInt(10);
                System.out.print(mes[i][j] + "");
            }
            System.out.println();
        }
        System.out.print("Introduce tu posicion: ");
        int x = sc.nextInt();
        int y = sc.nextInt();
        System.out.println("Tu posicion es : " + "(" + x + " , " + y + ")");
        int pos = mes[x][y];
        int contadorCercanos = 0;
        int sumCercanos =0 ;
        int iguales = 0;

        boolean pico = true;
        boolean valle  = true;

        // (i , j) son las corrdenadas que rodean nuestro punto (x, y)
        for (int i = x -1 ; i <= x+1; i++)
        {
            for (int j = y-1; j<= y+1; j++)
            {
                if (i >= 0  &&  i < num  &&  j > 0  &&  j < num  &&  (i != x || j != y))
                {
                    int cercanos = mes[i][j];
                    sumCercanos += cercanos;
                    contadorCercanos++;
                        if (cercanos == pos)
                        {
                            iguales++;
                        }
                        if (pos <= cercanos)
                        {
                            pico = false;
                        }
                        if (pos >= cercanos)
                        {
                            valle = false;
                        }
                }
            }
        }

        System.out.println(pico ? "Pico" : valle ? "Valle" :
                pos== Math.round((double)sumCercanos/contadorCercanos)|| iguales >= 3 ? "nada" : "meseta" );
    }//FIXME:La salida de este ejercicio, muestrra siempre "nada".
}