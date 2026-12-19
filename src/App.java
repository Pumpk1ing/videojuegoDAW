import java.util.Scanner;

public class App {
    
        // ---- Parte declarativa
        private static final Scanner teclado = new Scanner(System.in);
        // Arrays lineales que contienen los nombres de las plantas, su precio en la tienda, el dinero que producen
        //  y los símbolos gráficos para represnetar en las parcelas
        private static final String[] NOMBRES_PLANTAS = {"Hierbajo Feliz", "Girasol Tristón", "Arbusto Enfadado", "Hiperdestructor de mundos"};
        private static final int[] PRECIO_PLANTAS = {35, 80, 150, 0};
        private static final int[] PRODUCCION_PLANTAS = {20, 50, 100, 999};
        private static final String[] SIMBOLO_PLANTAS = {" :D", " :(", ">:(", "|*|"};

        // Arrays lineales que contienen los nombres de los productos de la tienda que NO son plantas y su precio
        private static final String[] NOMBRES_PRODUCTOS = {"Néctar de avispa", "Savia hipercalórica", "Granja killer 9000"};
        private static final int[] PRECIO_PRODUCTOS = {10, 30, 0};
        private static final int[] EFECTO_PRODUCTOS = {5, 10, -999};

        // Variables de la partida (se irán actualizando con las acciones del juego)
        private static  int dinero = 0;             // dinero actual
        private static  int turno = 0;              // número de turno (se resetea)
        private static  int renta = 0;              // cuánto cuesta la próxima renta
        private static final int turnosPorRenta = 8;     // cada cuántos turnos se paga
        private static int turnosHastaRenta = 0;   // cuenta atrás
        private static boolean finalPartida = false; // sacada del switch principal en la versión anterior

        // Array donde declaro las parcelas en las que se guardan las plantas y los productos del inventario
        private static int[] parcelas = new int[5];
        private static int[] productosGuardados = new int[NOMBRES_PRODUCTOS.length];
        private static int[] bonusParcelas = new int[5];

    public static void menuPrincipal() {
        System.out.println();
        System.out.println("------EL DINERO CRECE DE LOS ÁRBOLES------");
        System.out.println("       1. Empezar una partida");
        System.out.println("       2. Salir del programa");
        System.out.print("          Elige una opción: ");

    }

    private static void dibujarParcelas() {
        for (int i = 0; i < parcelas.length; i++) {
            System.out.print("+-------+ ");
        }
        System.out.println();

        for (int i = 0; i < parcelas.length; i++) {
            if (parcelas[i] == -1) {
                System.out.print("|       | ");
            } else {
                System.out.print("|  " + SIMBOLO_PLANTAS[parcelas[i]] + "  | ");
            }
        }
        System.out.println();

        for (int i = 0; i < parcelas.length; i++) {
            System.out.print("|-------| ");
        }
        System.out.println();

        for (int i = 0; i < parcelas.length; i++) {
            System.out.print("|  [" + (i + 1) + "]  | "); // +1 porque el array empieza en 0
        }
        System.out.println();

        for (int i = 0; i < parcelas.length; i++) {
            System.out.print("+-------+ ");
        }
        System.out.println();
    }

    


}