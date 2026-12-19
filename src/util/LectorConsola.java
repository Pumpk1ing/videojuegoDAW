package util;
import java.util.Scanner;

public class LectorConsola {
        public static int pedirEntero (Scanner teclado, String mensaje, int min, int max){
        //leer el teclado -> pide un número entre 1 y 4 y lo comprueba hasta que sea válido
        int valor=0;
        boolean valido;
        do { 
            valido = false;
            System.out.println(mensaje);
            //con método hasNextInt() comprobamos que sea un valor entero. Más adelante usaremos excepciones
            if (teclado.hasNextInt()){ //comprueba que el scanner tenga un número
                valor = teclado.nextInt(); 
                teclado.nextLine(); //Limpiamos el salto de línea
                if (valor >=min && valor<=max){
                    valido = true; // el nº escrito es correcto: cambio el valor de la bandera (boolean)

                }else{
                    System.out.println("El nº debe estar comprendido entre " + min + " y " + max);
                }

            }else{ //escribió un número que no era nº entero
                teclado.nextLine(); // descata lo que el usuario escribiera
                System.out.println("Escriba un número entero válido comprendido entre " + min + " y "+ max);

            }
        } while (!valido);
        return valor;
    }
 } 
