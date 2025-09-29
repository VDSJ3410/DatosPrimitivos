//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.

/**
 * Clase Principal, logica, ejemplos
 *
 * @author USUARIO
 * version 1.0
 */

public class Main {


    public static void main(String[] args) {
        //TIP Press <shortcut actionId="ShowIntentionActions"/> with your caret at the highlighted text
        // to see how IntelliJ IDEA suggests fixing it.
        System.out.print("Hello and welcome!");

        byte edad = 25;
        System.out.println("byte edad = " + edad);

        short anio = 2025;
        System.out.println("shirt año = " + anio);

        int poblacionCiudad = 1500000;
        System.out.println("int población ciudad = " + poblacionCiudad);

        long poblacionMundial = 8_000_000_000L;
        System.out.println("long población mundial = " + poblacionMundial);

        float precio = 99.99F;
        System.out.println("float precio = " + precio);

        double pi = 3.141592653589793;
        System.out.println("double p1 = " + pi);

        char inicial = 'C';
        System.out.println("char inicial = " + inicial);

        boolean esJavaGenial = true;
        System.out.println("boolean es Java genial = " + esJavaGenial);

        int suma = edad + anio;
        System.out.println("\nOperación Suma: año + edad = " + suma);

        int resta = anio - edad;
        System.out.println("\nOperación Resta: año + edad = " + resta);

        double division = pi / 2;
        System.out.println("\nOperación División: pi / 2 = " + division);

        double multiplicacion = pi / 2;
        System.out.println("\nOperación Multiplicación: pi * 2 = " + multiplicacion);

        boolean comparacion = poblacionCiudad > 1_000_000;
        System.out.println("\n¿La población de la ciudad es mayor a 1,000,000? " + comparacion);

        int precioEntero = (int) precio;
        System.out.println("\nCasting float -> int, precioEntero = " + precioEntero);
    }
}