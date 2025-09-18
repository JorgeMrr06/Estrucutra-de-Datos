package principal;

import implementaciones.BolsaGen;
import implementaciones.BolsaGenNum;
import excepciones.BolsaException;

public class Main {
    public static void main(String[] args) {
        // --- Testing BolsaGen with String type ---
        System.out.println("--- Testing BolsaGen with Strings ---");
        try {
            BolsaGen<String> bolsaCadenas = new BolsaGen<>(5);
            bolsaCadenas.agregar("Hola");
            bolsaCadenas.agregar("Mundo");
            bolsaCadenas.agregar("Java");
            
            System.out.println("Bolsa de cadenas: " + bolsaCadenas.getContador() + " elementos.");
            for (String s : bolsaCadenas) {
                System.out.println("Elemento: " + s);
            }

            bolsaCadenas.quitar("Mundo");
            System.out.println("Después de quitar 'Mundo', elementos restantes: " + bolsaCadenas.getContador());
            for (String s : bolsaCadenas) {
                System.out.println("Elemento: " + s);
            }
        } catch (BolsaException e) {
            System.err.println("Error en BolsaGen: " + e.getMessage());
        }

        System.out.println("\n--- Testing BolsaGenNum with Doubles ---");
        try {
            BolsaGenNum<Double> bolsaNumeros = new BolsaGenNum<>(10);
            bolsaNumeros.agregar(10.5);
            bolsaNumeros.agregar(20.0);
            bolsaNumeros.agregar(5.5);
            bolsaNumeros.agregar(15.0);
            bolsaNumeros.agregar(25.0);

            System.out.println("Bolsa de números: " + bolsaNumeros.getContador() + " elementos.");
            double suma = bolsaNumeros.suma();
            System.out.println("Suma de los elementos: " + suma);
            
            double promedio = bolsaNumeros.promedio();
            System.out.println("Promedio de los elementos: " + promedio);

            int mayores = bolsaNumeros.mayores();
            System.out.println("Número de elementos mayores al promedio: " + mayores);

        } catch (BolsaException e) {
            System.err.println("Error en BolsaGenNum: " + e.getMessage());
        }

        System.out.println("\n--- Testing BolsaGenNum with empty bag and negative capacity ---");
        try {
            BolsaGenNum<Double> bolsaVacia = new BolsaGenNum<>(0);
            bolsaVacia.suma(); // This should throw an exception
        } catch (BolsaException e) {
            System.err.println("Capturada la excepción esperada: " + e.getMessage());
        }
        
        try {
            BolsaGen<String> bolsaNegativa = new BolsaGen<>(-1); // This should throw an exception
        } catch (BolsaException e) {
            System.err.println("Capturada la excepción esperada por capacidad negativa: " + e.getMessage());
        }
    }
}