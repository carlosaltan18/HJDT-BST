package org.hojatrabajo;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.List;

/**
 * Diccionario Inglés-Español implementado con un árbol binario de búsqueda.
 *
 * <p>Carga palabras desde un archivo con formato {@code (english, spanish)}
 * y permite traducir textos completos palabra por palabra.</p>
 *
 * @author Tu Nombre
 * @version 1.0
 */
public class Dictionary {

    private final BinaryTree<Association<String, String>> bst;

    /**
     * Crea un diccionario vacío.
     */
    public Dictionary() {
        this.bst = new BinaryTree<>();
    }

    /**
     * Carga el diccionario desde un archivo de texto.
     * Cada línea debe tener el formato: {@code (english, spanish)}
     *
     * @param filePath Ruta del archivo diccionario.txt
     * @throws IOException Si el archivo no puede leerse
     */
    public void loadFromFile(String filePath) throws IOException {
        try (BufferedReader reader = new BufferedReader(new FileReader(filePath))) {
            String line;
            while ((line = reader.readLine()) != null) {
                line = line.trim();
                if (!line.isEmpty()) {
                    Association<String, String> assoc = parseLine(line);
                    if (assoc != null) {
                        bst.insert(assoc);
                    }
                }
            }
        }
    }

    /**
     * Parsea una línea con formato {@code (english, spanish)} y retorna
     * la {@link Association} correspondiente.
     *
     * @param line Línea a parsear
     * @return La asociación parseada, o {@code null} si el formato es inválido
     */
    private Association<String, String> parseLine(String line) {
        // Eliminar paréntesis: (house, casa) → house, casa
        if (!line.startsWith("(") || !line.endsWith(")")) {
            return null;
        }

        String content = line.substring(1, line.length() - 1); // "house, casa"
        String[] parts = content.split(",", 2);

        if (parts.length != 2) {
            return null;
        }

        String english = parts[0].trim().toLowerCase();
        String spanish = parts[1].trim();

        return new Association<>(english, spanish);
    }

    /**
     * Busca la traducción al español de una palabra en inglés.
     * La búsqueda es insensible a mayúsculas/minúsculas.
     *
     * @param englishWord La palabra en inglés a buscar
     * @return La traducción en español, o {@code null} si no se encontró
     */
    public String translate(String englishWord) {
        // Clave de búsqueda: valor nulo porque solo importa la clave para compareTo
        Association<String, String> searchKey = new Association<>(englishWord.toLowerCase(), null);
        Association<String, String> found = bst.search(searchKey);
        return (found != null) ? found.getValue() : null;
    }

    /**
     * Traduce un texto completo en inglés al español.
     * Las palabras no encontradas en el diccionario se encierran entre asteriscos.
     *
     * <p>Se preservan los signos de puntuación al final de cada token.</p>
     *
     * @param text El texto en inglés a traducir
     * @return El texto traducido
     */
    public String translateText(String text) {
        String[] tokens = text.split("\\s+");
        StringBuilder result = new StringBuilder();

        for (int i = 0; i < tokens.length; i++) {
            String token = tokens[i];

            // Separar puntuación final (. , ! ? ;)
            String punctuation = "";
            String word = token;

            if (!token.isEmpty() && !Character.isLetterOrDigit(token.charAt(token.length() - 1))) {
                punctuation = String.valueOf(token.charAt(token.length() - 1));
                word = token.substring(0, token.length() - 1);
            }

            String translation = translate(word);

            if (translation != null) {
                result.append(translation);
            } else {
                result.append("*").append(word).append("*");
            }

            result.append(punctuation);

            if (i < tokens.length - 1) {
                result.append(" ");
            }
        }

        return result.toString();
    }

    /**
     * Retorna todas las asociaciones del diccionario ordenadas
     * alfabéticamente por la palabra en inglés (recorrido in-order).
     *
     * @return Lista ordenada de asociaciones
     */
    public List<Association<String, String>> getSortedEntries() {
        return bst.inOrder();
    }

    /**
     * Expone el BST interno para pruebas unitarias.
     *
     * @return El árbol binario de búsqueda subyacente
     */
    public BinaryTree<Association<String, String>> getBST() {
        return bst;
    }
}
