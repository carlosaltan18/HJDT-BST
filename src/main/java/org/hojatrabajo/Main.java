package org.hojatrabajo;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.List;

/**
 * Clase principal del programa de traducción Inglés-Español.
 *
 * <p>Lee un diccionario desde {@code diccionario.txt}, construye un BST,
 * imprime el recorrido in-order y traduce el contenido de {@code texto.txt}.</p>
 *
 * @author Tu Nombre
 * @version 1.0
 */
public class Main {

    /**
     * Punto de entrada del programa.
     *
     * @param args Argumentos de línea de comandos (no utilizados)
     */
    public static void main(String[] args) {
        Dictionary dictionary = new Dictionary();

        // --- 1. Cargar diccionario ---
        try {
            dictionary.loadFromFile("diccionario.txt");
            System.out.println("Diccionario cargado exitosamente.\n");
        } catch (IOException e) {
            System.err.println("Error al leer diccionario.txt: " + e.getMessage());
            return;
        }

        // --- 2. Recorrido in-order ---
        System.out.println("=== Diccionario ordenado (in-order) ===");
        List<Association<String, String>> sorted = dictionary.getSortedEntries();
        for (Association<String, String> assoc : sorted) {
            System.out.print(assoc + " ");
        }
        System.out.println("\n");

        // --- 3. Traducir texto.txt ---
        System.out.println("=== Traducción de texto.txt ===");
        try (BufferedReader reader = new BufferedReader(new FileReader("texto.txt"))) {
            String line;
            while ((line = reader.readLine()) != null) {
                if (!line.trim().isEmpty()) {
                    System.out.println(dictionary.translateText(line));
                }
            }
        } catch (IOException e) {
            System.err.println("Error al leer texto.txt: " + e.getMessage());
        }
    }
}