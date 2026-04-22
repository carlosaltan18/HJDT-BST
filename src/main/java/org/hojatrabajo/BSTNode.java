package org.hojatrabajo;

/**
 * Nodo interno del árbol binario de búsqueda.
 *
 * @param <E> Tipo del dato almacenado en el nodo
 *
 * @author Tu Nombre
 * @version 1.0
 */
public class BSTNode<E> {

    private E data;
    private BSTNode<E> left;
    private BSTNode<E> right;

    /**
     * Crea un nodo hoja con el dato especificado.
     *
     * @param data El dato a almacenar
     */
    public BSTNode(E data) {
        this.data = data;
        this.left = null;
        this.right = null;
    }

    /**
     * Retorna el dato almacenado en este nodo.
     *
     * @return El dato del nodo
     */
    public E getData() {
        return data;
    }

    /**
     * Establece el dato del nodo.
     *
     * @param data El nuevo dato
     */
    public void setData(E data) {
        this.data = data;
    }

    /**
     * Retorna el hijo izquierdo.
     *
     * @return Nodo hijo izquierdo
     */
    public BSTNode<E> getLeft() {
        return left;
    }

    /**
     * Establece el hijo izquierdo.
     *
     * @param left Nodo a asignar como hijo izquierdo
     */
    public void setLeft(BSTNode<E> left) {
        this.left = left;
    }

    /**
     * Retorna el hijo derecho.
     *
     * @return Nodo hijo derecho
     */
    public BSTNode<E> getRight() {
        return right;
    }

    /**
     * Establece el hijo derecho.
     *
     * @param right Nodo a asignar como hijo derecho
     */
    public void setRight(BSTNode<E> right) {
        this.right = right;
    }
}