package org.hojatrabajo;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;


/**
 * Pruebas unitarias para los métodos de inserción y búsqueda
 * del árbol binario de búsqueda del diccionario.
 *
 */
class DictionaryTest {

    private BinaryTree<Association<String, String>> bst;

    /**
     * Inicializa un BST fresco antes de cada prueba.
     */
    @BeforeEach
    void setUp() {
        bst = new BinaryTree<>();
    }

    // ===================== PRUEBAS DE INSERCIÓN =====================

    @Test
    @DisplayName("Insertar un elemento en árbol vacío: debe quedar como raíz")
    void testInsertIntoEmptyTree() {
        bst.insert(new Association<>("house", "casa"));
        Association<String, String> result = bst.search(new Association<>("house", null));
        assertNotNull(result, "El elemento insertado debería encontrarse");
        assertEquals("casa", result.getValue());
    }

    @Test
    @DisplayName("Insertar múltiples elementos y verificar que todos existen")
    void testInsertMultipleElements() {
        bst.insert(new Association<>("house", "casa"));
        bst.insert(new Association<>("dog", "perro"));
        bst.insert(new Association<>("yes", "sí"));

        assertNotNull(bst.search(new Association<>("house", null)));
        assertNotNull(bst.search(new Association<>("dog", null)));
        assertNotNull(bst.search(new Association<>("yes", null)));
    }

    @Test
    @DisplayName("Insertar elemento duplicado no debe crear duplicados")
    void testInsertDuplicateDoesNotDuplicate() {
        bst.insert(new Association<>("dog", "perro"));
        bst.insert(new Association<>("dog", "can")); // duplicado

        // In-order solo debe tener un elemento con clave "dog"
        long count = bst.inOrder().stream()
                .filter(a -> a.getKey().equals("dog"))
                .count();
        assertEquals(1, count, "No debe haber duplicados en el árbol");
    }

    // ===================== PRUEBAS DE BÚSQUEDA =====================

    @Test
    @DisplayName("Buscar elemento existente retorna la asociación correcta")
    void testSearchExistingElement() {
        bst.insert(new Association<>("woman", "mujer"));
        Association<String, String> result = bst.search(new Association<>("woman", null));

        assertNotNull(result);
        assertEquals("mujer", result.getValue());
    }

    @Test
    @DisplayName("Buscar elemento inexistente retorna null")
    void testSearchNonExistingElement() {
        bst.insert(new Association<>("house", "casa"));
        Association<String, String> result = bst.search(new Association<>("cat", null));

        assertNull(result, "Buscar un elemento inexistente debe retornar null");
    }

    @Test
    @DisplayName("Buscar en árbol vacío retorna null")
    void testSearchInEmptyTree() {
        Association<String, String> result = bst.search(new Association<>("hello", null));
        assertNull(result, "Buscar en árbol vacío debe retornar null");
    }

    @Test
    @DisplayName("Recorrido in-order produce elementos en orden alfabético")
    void testInOrderSorted() {
        bst.insert(new Association<>("house", "casa"));
        bst.insert(new Association<>("dog", "perro"));
        bst.insert(new Association<>("woman", "mujer"));
        bst.insert(new Association<>("homework", "tarea"));
        bst.insert(new Association<>("town", "pueblo"));
        bst.insert(new Association<>("yes", "sí"));

        var sorted = bst.inOrder();
        assertEquals("dog", sorted.get(0).getKey());
        assertEquals("homework", sorted.get(1).getKey());
        assertEquals("house", sorted.get(2).getKey());
        assertEquals("town", sorted.get(3).getKey());
        assertEquals("woman", sorted.get(4).getKey());
        assertEquals("yes", sorted.get(5).getKey());
    }

    @Test
    @DisplayName("Traducción de palabra en mayúsculas funciona correctamente")
    void testCaseInsensitiveTranslation() {
        Dictionary dict = new Dictionary();
        dict.getBST().insert(new Association<>("woman", "mujer"));

        String result = dict.translate("WOMAN");
        assertEquals("mujer", result, "La búsqueda debe ser insensible a mayúsculas");
    }
}