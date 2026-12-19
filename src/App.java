import java.util.Scanner;
import util.LectorConsola;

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

    public static void mostrarMenu1() {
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

    private static void iniciarPartida() {
        dinero = 200;
        turno = 1;
        renta = 100;
        turnosHastaRenta = turnosPorRenta;
        finalPartida = false;

        for (int i = 0; i < parcelas.length; i++) {
            parcelas[i] = -1;           // parcelas vacías
            bonusParcelas[i] = 0;       // sin bonus
        }
        for (int i = 0; i < productosGuardados.length; i++) {
            productosGuardados[i] = 0;  // inventario vacío
        }
    }

    private static void jugarPartida() {
        iniciarPartida();

        while (!finalPartida) {
            mostrarMenu2();
            int accion = LectorConsola.pedirEntero(teclado, ": ", 1, 5);
            ejecutarOpcion(accion);
        }
    }

     private static void mostrarMenu2() {
        System.out.println();
        System.out.println("Turno " + turno + " | Dinero: " + dinero + " | Renta a pagar: " + renta + " en " + turnosHastaRenta + " turnos");
        System.out.println();

        dibujarParcelas();

        System.out.println("1. Comprar plantas");
        System.out.println("2. Comprar productos");
        System.out.println("3. Gestionar productos");
        System.out.println("4. Pasar de turno");
        System.out.println("5. Terminar partida");
    }

    private static void ejecutarOpcion(int accion) {
        switch (accion) {
            case 1:
                comprarPlantas();
                break;
            case 2:
                comprarProductos();
                break;
            case 3:
                
                break;
            case 4:
                
                break;
            case 5:
                finalPartida = true;
                break;
            default:
                System.out.println("Acción no válida.");
        }
    }

    private static void comprarPlantas() {
        System.out.println("        --PLANTAS A COMPRAR--");
        for (int i = 0; i < NOMBRES_PLANTAS.length; i++) {
            System.out.println((i + 1) + ". " + SIMBOLO_PLANTAS[i] + " " + NOMBRES_PLANTAS[i]
                    + " - " + PRECIO_PLANTAS[i] + " dinero (produce " + PRODUCCION_PLANTAS[i] + " por turno)");
        }
        System.out.println("0. Cancelar");
        System.out.println("Dinero disponible: " + dinero);
        int accionPlanta = LectorConsola.pedirEntero(teclado, "¿Qué planta quieres comprar?: ", 0, NOMBRES_PLANTAS.length);

        if (accionPlanta == 0) {
            System.out.println("Compra cancelada.");
        } else {
            int planta = accionPlanta - 1; // los arrays empiezan en 0
            if (dinero < PRECIO_PLANTAS[planta]) {
                System.out.println("No tienes dinero suficiente para " + NOMBRES_PLANTAS[planta] + ".");
            } else {
                int parcelaElegida = elegirParcela("¿En qué parcela");
                if (parcelaElegida == -1) {
                    System.out.println("Compra cancelada.");
                } else if (parcelas[parcelaElegida] != -1) {
                    System.out.println("Esa parcela ya está ocupada.");
                } else {
                    dinero = dinero - PRECIO_PLANTAS[planta];
                    parcelas[parcelaElegida] = planta;
                }
            }
        }
    }

    private static void comprarProductos() {
        System.out.println("        --PRODUCTOS A COMPRAR--");
        for (int i = 0; i < NOMBRES_PRODUCTOS.length; i++) {
            System.out.println((i + 1) + ". " + NOMBRES_PRODUCTOS[i] + " - " + PRECIO_PRODUCTOS[i]
                    + " dinero (da +" + EFECTO_PRODUCTOS[i] + " de producción por turno)");
        }
        System.out.println("0. Cancelar");
        System.out.println("Dinero disponible: " + dinero);
        int accionProducto = LectorConsola.pedirEntero(teclado, "¿Qué producto quieres comprar?: ", 0, NOMBRES_PRODUCTOS.length);

        if (accionProducto == 0) {
            System.out.println("Compra cancelada.");
        } else {
            int producto = accionProducto - 1;
            if (dinero < PRECIO_PRODUCTOS[producto]) {
                System.out.println("No tienes dinero suficiente para " + NOMBRES_PRODUCTOS[producto] + ".");
            } else {
                dinero = dinero - PRECIO_PRODUCTOS[producto];
                productosGuardados[producto]++; // suma una unidad al inventario
                System.out.println("Has comprado " + NOMBRES_PRODUCTOS[producto] + ".");
            }
        }
    }

    private static void gestionarProductos() {
        System.out.println("        --INVENTARIO--");
        for (int i = 0; i < NOMBRES_PRODUCTOS.length; i++) {
            System.out.println((i + 1) + ". " + NOMBRES_PRODUCTOS[i]
                    + " - tienes " + productosGuardados[i] + " (da +" + EFECTO_PRODUCTOS[i] + " de producción por turno)");
        }
        System.out.println("0. Cancelar");
        int accionUso = LectorConsola.pedirEntero(teclado, "¿Qué producto quieres usar?: ", 0, NOMBRES_PRODUCTOS.length);

        if (accionUso == 0) {
            System.out.println("Uso cancelado.");
        } else {
            int producto = accionUso - 1;
            if (productosGuardados[producto] <= 0) {
                System.out.println("No tienes " + NOMBRES_PRODUCTOS[producto] + ".");
            } else {
                int parcelaElegida = elegirParcela("¿En qué parcela lo quieres usar");
                if (parcelaElegida == -1) {
                    System.out.println("Uso cancelado.");
                } else if (parcelas[parcelaElegida] == -1) {
                    System.out.println("Esa parcela está vacía, no hay planta a la que dárselo.");
                } else {
                    productosGuardados[producto]--;
                    bonusParcelas[parcelaElegida] += EFECTO_PRODUCTOS[producto];
                    System.out.println("Has usado " + NOMBRES_PRODUCTOS[producto] + " en "
                            + NOMBRES_PLANTAS[parcelas[parcelaElegida]] + " (parcela " + (parcelaElegida + 1) + ").");
                }
            }
        }
    }

    private static void pasarTurno() {
        int ingresos = 0; // dinero que suben las plantas este turno
        for (int i = 0; i < parcelas.length; i++) {
            if (parcelas[i] != -1) {
                ingresos += PRODUCCION_PLANTAS[parcelas[i]] + bonusParcelas[i];
            }
        }
        dinero += ingresos;
        System.out.println("Tus plantas han producido " + ingresos + " de dinero.");
        turno++;
        turnosHastaRenta--;

        if (turnosHastaRenta == 0) {
            if (dinero >= renta) {
                dinero = dinero - renta;
                System.out.println("Has pagado la renta de " + renta + ".");
                turnosHastaRenta = turnosPorRenta;
                renta += 50;
            } else {
                System.out.println("No puedes pagar la renta. Has perdido en el turno " + turno + ".");
                finalPartida = true;
            }
        }
    }

     private static int elegirParcela(String parcela) {
        String mensaje = parcela + " (1-" + parcelas.length + ", 0 para cancelar)? ";
        return LectorConsola.pedirEntero(teclado, mensaje, 0, parcelas.length) - 1; // el usuario ve 1-5, el array usa 0-4
    }
    

    public static void main(String[] args) {
        mostrarMenu1();
        int opcion = LectorConsola.pedirEntero(teclado, "", 1, 2);

        if (opcion == 1) {
            jugarPartida();
        } else {
            System.out.println("¡Hasta pronto!");
        }
    }



}