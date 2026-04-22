package org.hojatrabajo;

/**
 * Representa una asociación clave-valor para el diccionario Inglés-Español.
 *
 * @param <K> Tipo de la clave (palabra en inglés)
 * @param <V> Tipo del valor (traducción en español)
 *
 * @author Tu Nombre
 * @version 1.0
 */
public class Association<K extends Comparable<K>, V> implements Comparable<Association<K, V>> {

    private K key;
    private V value;

    /**
     * Construye una asociación con clave y valor.
     *
     * @param key   La clave (palabra en inglés)
     * @param value El valor (traducción en español)
     */
    public Association(K key, V value) {
        this.key = key;
        this.value = value;
    }

    /**
     * Retorna la clave de la asociación.
     *
     * @return La clave
     */
    public K getKey() {
        return key;
    }

    /**
     * Retorna el valor de la asociación.
     *
     * @return El valor
     */
    public V getValue() {
        return value;
    }

    /**
     * Establece un nuevo valor para la asociación.
     *
     * @param value El nuevo valor
     */
    public void setValue(V value) {
        this.value = value;
    }

    /**
     * Compara esta asociación con otra basándose en la clave.
     *
     * @param other La otra asociación a comparar
     * @return Negativo, cero o positivo según el orden lexicográfico de las claves
     */
    @Override
    public int compareTo(Association<K, V> other) {
        return this.key.compareTo(other.key);
    }

    /**
     * Representación en cadena de la asociación.
     *
     * @return String con formato (clave, valor)
     */
    @Override
    public String toString() {
        return "(" + key + ", " + value + ")";
    }
}