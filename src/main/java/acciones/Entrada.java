package acciones;

import java.util.Scanner;

// Lecturas seguras: si el usuario escribe algo inválido, se vuelve a pedir sin cerrar el programa
public class Entrada {

    public static int leerEntero(Scanner teclado, String mensaje) {
        while (true) {
            System.out.print(mensaje);
            String texto = teclado.nextLine().trim();
            try {
                return Integer.parseInt(texto);
            } catch (NumberFormatException e) {
                System.out.println("Error: ingrese un número entero válido.");
            }
        }
    }

    public static int leerEnteroEnRango(Scanner teclado, String mensaje, int min, int max) {
        while (true) {
            int valor = leerEntero(teclado, mensaje);
            if (valor >= min && valor <= max) {
                return valor;
            }
            System.out.println("Error: ingrese un número entre " + min + " y " + max + ".");
        }
    }

    public static int leerEnteroNoNegativo(Scanner teclado, String mensaje) {
        while (true) {
            int valor = leerEntero(teclado, mensaje);
            if (valor >= 0) {
                return valor;
            }
            System.out.println("Error: el valor no puede ser negativo.");
        }
    }

    public static double leerDecimalNoNegativo(Scanner teclado, String mensaje) {
        while (true) {
            System.out.print(mensaje);
            String texto = teclado.nextLine().trim().replace(',', '.');
            try {
                double valor = Double.parseDouble(texto);
                if (valor >= 0) {
                    return valor;
                }
                System.out.println("Error: el valor no puede ser negativo.");
            } catch (NumberFormatException e) {
                System.out.println("Error: ingrese un número válido (ejemplo: 2.50).");
            }
        }
    }

    public static String leerTexto(Scanner teclado, String mensaje) {
        while (true) {
            System.out.print(mensaje);
            String texto = teclado.nextLine().trim();
            if (!texto.isEmpty()) {
                return texto;
            }
            System.out.println("Error: este dato no puede estar vacío.");
        }
    }

    // Código de producto: exactamente 8 dígitos
    public static int leerCodigo(Scanner teclado, String mensaje) {
        while (true) {
            System.out.print(mensaje);
            String texto = teclado.nextLine().trim();
            if (texto.matches("\\d{8}")) {
                return Integer.parseInt(texto);
            }
            System.out.println("Error: recuerde que son 8 números por código.");
        }
    }

    // Los 6 dígitos finales del código (el prefijo de la categoría no se toca)
    public static int leerSufijo(Scanner teclado, String mensaje) {
        while (true) {
            System.out.print(mensaje);
            String texto = teclado.nextLine().trim();
            if (texto.matches("\\d{6}")) {
                return Integer.parseInt(texto);
            }
            System.out.println("Error: debe ingresar exactamente 6 números.");
        }
    }

    public static boolean confirmar(Scanner teclado, String mensaje) {
        while (true) {
            System.out.print(mensaje);
            String texto = teclado.nextLine().trim();
            if (texto.equalsIgnoreCase("S")) {
                return true;
            }
            if (texto.equalsIgnoreCase("N")) {
                return false;
            }
            System.out.println("Error: responda S o N.");
        }
    }

    public static void pausa(Scanner teclado) {
        System.out.print("\nPresione Enter para continuar...");
        teclado.nextLine();
    }
}
