import java.util.Scanner;

public class Pokemon {
    public class Constantes {

        /*Tipos actuales de pokemon*/

        public static String[] tiposPokemon = {
                "ACERO",
                "AGUA",
                "BICHO",
                "DRAGÓN",
                "ELÉCTRICO",
                "FANTASMA",
                "FUEGO",
                "HADA",
                "HIELO",
                "LUCHA",
                "NORMAL",
                "PLANTA",
                "PSÍQUICO",
                "ROCA",
                "SINIESTRO",
                "TIERRA",
                "VENENO",
                "VOLADOR"
        };

        /*Mensaje segun la eficacia*/
        public static String[] MENSAJES_EFICACIAS = {
                "NO ES MUY EFICAZ",
                "NEUTRO",
                "ES MUY EFICAZ",
                "NO AFECTA",
                "DOBLEMENTE EFICAZ",
                "DOBLEMENTE NO MUY EFICAZ"
        };

    /*INDICES de los mensaje anteriores
        Asi no debes recordar en que posicion esta cada uno
    */

        public static int INDICE_NME=0;
        public static int INDICE_NEUTRO=1;
        public static int INDICE_EME=2;
        public static int INDICE_NA=3;
        public static int INDICE_DE=4;
        public static int INDICE_DNE=5;

        /*Eficiacias*/

        public static double EFICACIA_DE=4;         /*DOBLEMENTE EFICAZ*/
        public static double EFICACIA_EME=2;        /*ES MUY EFICAZ*/
        public static double EFICACIA_NEUTRO=1;
        public static double EFICACIA_NME=0.5;      /*NO ES MUY EFICAZ*/
        public static double EFICACIA_DNE=0.25;     /*DOBLEMENTE NO ES EFICAZ*/
        public static double EFICACIA_NA=0;         /*NO AFECTA*/

        /*
            FILAS = Pokemon atacante
            COLUMNAS = Pokemon que recibe el ataque

            Significados de los números:
                - 0.5: el atacante hace la mitad de daño al oponente (No es muy eficaz)
                - 1: el atacante hace un daño neutro al oponente (No se da información pero diremos neutro)
                - 2: el atacante hace el doble de daño al oponente (Es muy eficaz)
                - 0: el atacante hace un daño nulo al oponente (No afecta)

        */
        public static double[][] efectividadesPokemon = {

                /*ACERO   AGUA   BICHO   DRAGON   ELÉC   FANT   FUEGO   HADA   HIELO   LUCHA   NORMAL   PLANTA   PSI   ROCA   SINIE  TIERRA   VENENO   VOLADOR   */
                { 0.5   , 0.5  ,   1   ,   1    , 0.5  ,  1   ,  0.5   ,  2  ,   2   ,   1   ,    1    ,   1   ,  1   ,  2  ,   1   ,   1   ,    1   ,   1},   //ACERO
                {  1    , 0.5  ,   1   ,  0.5   ,  1   ,  1   ,   2    ,  1  ,   1   ,   1   ,    1    ,  0.5  ,  1   ,  2  ,   1   ,   2   ,    1   ,   1},   //AGUA
                { 0.5   ,  1   ,   1   ,   1    ,  1   , 0.5  ,  0.5   , 0.5 ,   1   ,  0.5  ,    1    ,   2   ,  2   ,  1  ,   2   ,   1   ,   0.5  ,  0.5},  //BICHO
                { 0.5   ,  1   ,   1   ,   2    ,  1   ,  1   ,   1    ,  0  ,   1   ,   1   ,    1    ,   1   ,  1   ,  1  ,   1   ,   1   ,    1   ,   1},   // DRAGÓN
                {  1    ,  2   ,   1   ,  0.5   , 0.5  ,  1   ,   1    ,  1  ,   1   ,   1   ,    1    ,  0.5  ,  1   ,  1  ,   1   ,   0   ,    1   ,   2},   // ELÉCTRICO
                {  1    ,  1   ,   1   ,   1    ,  1   ,  2   ,   1    ,  1  ,   1   ,   1   ,    0    ,   1   ,  2   ,  1  ,  0.5  ,   1   ,    1   ,   1},   // FANTASMA
                {  2    , 0.5  ,   2   ,  0.5   ,  1   ,  1   ,  0.5   ,  1  ,   2   ,   1   ,    1    ,   2   ,  1   , 0.5 ,   1   ,   1   ,    1   ,   1},   // FUEGO
                { 0.5   ,  1   ,   1   ,   2    ,  1   ,  1   ,  0.5   ,  1  ,   1   ,   2   ,    1    ,   1   ,  1   ,  1  ,   2   ,   1   ,   0.5  ,   1},   // HADA
                { 0.5   , 0.5  ,   1   ,   2    ,  1   ,  1   ,  0.5   ,  1  ,  0.5  ,   1   ,    1    ,   2   ,  1   ,  1  ,   1   ,   2   ,    1   ,   2},   // HIELO
                {  2    ,  1   ,  0.5  ,   1    ,  1   ,  0   ,   1    , 0.5 ,   2   ,   1   ,    2    ,   1   , 0.5  ,  2  ,   2   ,   1   ,   0.5  ,  0.5},  // LUCHA
                { 0.5   ,  1   ,   1   ,   1    ,  1   ,  0   ,   1    ,  1  ,   1   ,   1   ,    1    ,   1   ,  1   , 0.5 ,   1   ,   1   ,    1   ,   1},   // NORMAL
                { 0.5   ,  2   ,  0.5  ,  0.5   ,  1   ,  1   ,  0.5   ,  1  ,   1   ,   1   ,    1    ,  0.5  ,  1   ,  2  ,   1   ,   2   ,   0.5  ,  0.5},  // PLANTA
                { 0.5   ,  1   ,   1   ,   1    ,  1   ,  1   ,   1    ,  1  ,   1   ,   2   ,    1    ,   1   , 0.5  ,  1  ,   0   ,   1   ,    2   ,   1},   // PSÍQUICO
                { 0.5   ,  1   ,   2   ,   1    ,  1   ,  1   ,   2    ,  1  ,   2   ,  0.5  ,    1    ,   1   ,  1   ,  1  ,   1   ,  0.5  ,    1   ,   2},   // ROCA
                {  1    ,  1   ,   1   ,   1    ,  1   ,  2   ,   1    , 0.5 ,   1   ,  0.5  ,    1    ,   1   ,  2   ,  1  ,  0.5  ,   1   ,    1   ,   1},   // SINIESTRO
                {  2    ,  1   ,  0.5  ,   1    ,  2   ,  1   ,   2    ,  1  ,   1   ,   1   ,    1    ,  0.5  ,  1   ,  2  ,   1   ,   1   ,    2   ,   0},   // TIERRA
                {  0    ,  1   ,   1   ,   1    ,  1   , 0.5  ,   1    ,  2  ,   1   ,   1   ,    1    ,   2   ,  1   , 0.5 ,   1   ,  0.5  ,   0.5  ,   1},   // VENENO
                { 0.5   ,  1   ,   2   ,   1    , 0.5  ,  1   ,   1    ,  1  ,   1   ,   2   ,    1    ,   2   ,  1   , 0.5 ,   1   ,   1   ,    1   ,   1}    // VOLADOR
        };

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int opcion;

        do {
            System.out.println("1) Debilidades  2) Eficaces  3) Todos  4) Batalla");
            opcion = sc.nextInt();
        } while (opcion < 1 || opcion > 4);

        switch (opcion) {
            case 1:
                System.out.println(mostrarDebilidades(sc));
                break;
            case 2:
                System.out.println(mostrarEficaces(sc));
                break;
            case 3:
                System.out.println(todosMultiplicadores(sc));
                break;
            case 4:
                System.out.println(mostrarBatalla(sc));
                break;
        }
    }

	
	public static void mostrarTipos() {
	        for (int i = 0; i < tiposPokemon.length; i++) {
	            System.out.println(i + " - " + tiposPokemon[i]);
	        }
	    }
	
	    public static int pedirTipo(Scanner sc, String pregunta) {
	        int elegido;
	        mostrarTipos();
	        do {
	            System.out.println(pregunta);
	            elegido = sc.nextInt();
	        } while (elegido < 0 || elegido >= tiposPokemon.length);
	        return elegido;
	    }
	

    public static int pedirCantidadTipos(Scanner sc) {
        int cantidad;
        do {
            System.out.println("Rival de 1 o 2 tipos?");
            cantidad = sc.nextInt();
        } while (cantidad != 1 && cantidad != 2);
        return cantidad;
    }

    public static String mensajeEficacia(double multiplicador) {
        if (multiplicador == EFICACIA_NA) {
            return MENSAJES_EFICACIAS[INDICE_NA];
        }
        if (multiplicador == EFICACIA_DNE) {
            return MENSAJES_EFICACIAS[INDICE_DNE];
        }
        if (multiplicador < EFICACIA_NEUTRO) {
            return MENSAJES_EFICACIAS[INDICE_NME];
        }
        if (multiplicador == EFICACIA_DE) {
            return MENSAJES_EFICACIAS[INDICE_DE];
        }
        if (multiplicador > EFICACIA_NEUTRO) {
            return MENSAJES_EFICACIAS[INDICE_EME];
        }
        return MENSAJES_EFICACIAS[INDICE_NEUTRO];
    }

    public static String mostrarDebilidades(Scanner sc) {
        int cantidad = pedirCantidadTipos(sc);
        int tipoUno = pedirTipo(sc, "Tipo 1 del rival:");
        int tipoDos = 0;
        if (cantidad == 2) {
            tipoDos = pedirTipo(sc, "Tipo 2 del rival:");
        }

        String salida = "";
        for (int atacante = 0; atacante < tiposPokemon.length; atacante++) {
            double multiplicador = efectividadesPokemon[atacante][tipoUno];
            if (cantidad == 2) {
                multiplicador = multiplicador * efectividadesPokemon[atacante][tipoDos];
            }
            if (multiplicador > EFICACIA_NEUTRO) {
                salida = salida + tiposPokemon[atacante] + " : x" + multiplicador + " (" + mensajeEficacia(multiplicador) + ")\n";
            }
        }
        if (salida.length() == 0) {
            return "Sin debilidades";
        }
        return salida;
    }

    public static String mostrarEficaces(Scanner sc) {
            int atacante = pedirTipo(sc, "Tipo que pega:");
            String salida = "";
            for (int defensor = 0; defensor < tiposPokemon.length; defensor++) {
                double multiplicador = efectividadesPokemon[atacante][defensor];
                if (multiplicador > EFICACIA_NEUTRO) {
                    salida = salida + tiposPokemon[defensor] + " : x" + multiplicador + "\n";
                }
            }
            if (salida.length() == 0) {
                return "Ninguno";
            }
            return salida;
        }
    
        public static String todosMultiplicadores(Scanner sc) {
            int atacante = pedirTipo(sc, "Tipo que pega:");
            String salida = "";
            for (int defensor = 0; defensor < tiposPokemon.length; defensor++) {
                double multiplicador = efectividadesPokemon[atacante][defensor];
                salida = salida + tiposPokemon[defensor] + " : x" + multiplicador + " (" + mensajeEficacia(multiplicador) + ")\n";
            }
            return salida;
        }

    public static String mostrarBatalla(Scanner sc) {
        int atacante = pedirTipo(sc, "Tipo atacante:");
        int cantidad = pedirCantidadTipos(sc);
        int rivalUno = pedirTipo(sc, "Tipo 1 del rival:");
        int rivalDos = 0;
        if (cantidad == 2) {
            rivalDos = pedirTipo(sc, "Tipo 2 del rival:");
        }

        double multiplicador = efectividadesPokemon[atacante][rivalUno];
        if (cantidad == 2) {
            multiplicador = multiplicador * efectividadesPokemon[atacante][rivalDos];
        }
        return "x" + multiplicador + " -> " + mensajeEficacia(multiplicador);
    }
}
}


