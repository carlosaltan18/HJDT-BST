package org.hojatrabajo;
import java.util.ArrayList;
import java.util.List;

/**
 * Árbol Binario de Búsqueda (BST) genérico.
 * Soporta inserción, búsqueda y recorrido in-order.
 *
 * <p>Referencia: Bailey, D. (2007). Java Structures. McGraw-Hill.</p>
 *
 * @param <E> Tipo de los elementos; debe ser Comparable
 *
 * @author Tu Nombre
 * @version 1.0
 */
public class BinaryTree<E extends Comparable<E>> {

    private BSTNode<E> root;

    /**
     * Crea un árbol binario de búsqueda vacío.
     */
    public BinaryTree() {
        this.root = null;
    }

    /**
     * Inserta un elemento en el árbol manteniendo la propiedad BST.
     * Si el elemento ya existe (compareTo == 0), no se duplica.
     *
     * @param element El elemento a insertar
     */
    public void insert(E element) {
        root = insertRecursive(root, element);
    }

    /**
     * Método auxiliar recursivo para insertar un elemento.
     *
     * @param node    Nodo actual en la recursión
     * @param element Elemento a insertar
     * @return El nodo raíz del subárbol modificado
     */
    private BSTNode<E> insertRecursive(BSTNode<E> node, E element) {
        if (node == null) {
            return new BSTNode<>(element);
        }

        int cmp = element.compareTo(node.getData());

        if (cmp < 0) {
            node.setLeft(insertRecursive(node.getLeft(), element));
        } else if (cmp > 0) {
            node.setRight(insertRecursive(node.getRight(), element));
        }
        // Si cmp == 0, el elemento ya existe; no se inserta duplicado

        return node;
    }

    /**
     * Busca un elemento en el árbol por su valor de comparación.
     *
     * @param element El elemento a buscar (se usa compareTo para la comparación)
     * @return El elemento encontrado, o {@code null} si no existe
     */
    public E search(E element) {
        return searchRecursive(root, element);
    }

    /**
     * Método auxiliar recursivo para buscar un elemento.
     *
     * @param node    Nodo actual en la recursión
     * @param element Elemento a buscar
     * @return El elemento encontrado, o {@code null} si no existe
     */
    private E searchRecursive(BSTNode<E> node, E element) {
        if (node == null) {
            return null;
        }

        int cmp = element.compareTo(node.getData());

        if (cmp == 0) {
            return node.getData();
        } else if (cmp < 0) {
            return searchRecursive(node.getLeft(), element);
        } else {
            return searchRecursive(node.getRight(), element);
        }
    }

    /**
     * Realiza un recorrido in-order (izquierda - raíz - derecha) del árbol
     * y retorna los elementos en una lista ordenada.
     *
     * @return Lista con los elementos en orden ascendente
     */
    public List<E> inOrder() {
        List<E> result = new ArrayList<>();
        inOrderRecursive(root, result);
        return result;
    }

    /**
     * Método auxiliar recursivo para el recorrido in-order.
     *
     * @param node   Nodo actual
     * @param result Lista donde se acumulan los elementos visitados
     */
    private void inOrderRecursive(BSTNode<E> node, List<E> result) {
        if (node != null) {
            inOrderRecursive(node.getLeft(), result);
            result.add(node.getData());
            inOrderRecursive(node.getRight(), result);
        }
    }

    /**
     * Indica si el árbol está vacío.
     *
     * @return {@code true} si no tiene elementos, {@code false} en caso contrario
     */
    public boolean isEmpty() {
        return root == null;
    }
}