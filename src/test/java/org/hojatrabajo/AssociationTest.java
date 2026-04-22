package org.hojatrabajo;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Pruebas unitarias para la clase {@link Association}.
 *
 * @author Tu Nombre
 * @version 1.0
 */
class AssociationTest {

    // ===================== CONSTRUCTOR Y GETTERS =====================

    @Test
    @DisplayName("Constructor asigna clave y valor correctamente")
    void testConstructorAssignsKeyAndValue() {
        Association<String, String> assoc = new Association<>("house", "casa");

        assertEquals("house", assoc.getKey());
        assertEquals("casa", assoc.getValue());
    }

    @Test
    @DisplayName("Constructor permite valor null")
    void testConstructorAllowsNullValue() {
        Association<String, String> assoc = new Association<>("house", null);

        assertEquals("house", assoc.getKey());
        assertNull(assoc.getValue());
    }

    @Test
    @DisplayName("Constructor permite clave de tipo Integer")
    void testConstructorWithIntegerKey() {
        Association<Integer, String> assoc = new Association<>(42, "cuarenta y dos");

        assertEquals(42, assoc.getKey());
        assertEquals("cuarenta y dos", assoc.getValue());
    }

    // ===================== SETTER =====================

    @Test
    @DisplayName("setValue actualiza el valor correctamente")
    void testSetValueUpdatesValue() {
        Association<String, String> assoc = new Association<>("dog", "perro");
        assoc.setValue("can");

        assertEquals("can", assoc.getValue());
    }

    @Test
    @DisplayName("setValue puede asignar null")
    void testSetValueToNull() {
        Association<String, String> assoc = new Association<>("dog", "perro");
        assoc.setValue(null);

        assertNull(assoc.getValue());
    }

    @Test
    @DisplayName("setValue no modifica la clave")
    void testSetValueDoesNotChangeKey() {
        Association<String, String> assoc = new Association<>("dog", "perro");
        assoc.setValue("can");

        assertEquals("dog", assoc.getKey());
    }

    // ===================== COMPARE TO =====================

    @Test
    @DisplayName("compareTo retorna 0 para asociaciones con la misma clave")
    void testCompareToEqualKeys() {
        Association<String, String> a1 = new Association<>("house", "casa");
        Association<String, String> a2 = new Association<>("house", "vivienda");

        assertEquals(0, a1.compareTo(a2));
    }

    @Test
    @DisplayName("compareTo retorna negativo cuando la clave es menor")
    void testCompareToLesserKey() {
        Association<String, String> a1 = new Association<>("dog", "perro");
        Association<String, String> a2 = new Association<>("house", "casa");

        assertTrue(a1.compareTo(a2) < 0);
    }

    @Test
    @DisplayName("compareTo retorna positivo cuando la clave es mayor")
    void testCompareToGreaterKey() {
        Association<String, String> a1 = new Association<>("yes", "sí");
        Association<String, String> a2 = new Association<>("house", "casa");

        assertTrue(a1.compareTo(a2) > 0);
    }

    @Test
    @DisplayName("compareTo es consistente: a.compareTo(b) == -b.compareTo(a)")
    void testCompareToSymmetry() {
        Association<String, String> a1 = new Association<>("dog", "perro");
        Association<String, String> a2 = new Association<>("yes", "sí");

        int forward = a1.compareTo(a2);
        int backward = a2.compareTo(a1);

        assertTrue(forward < 0);
        assertTrue(backward > 0);
    }

    @Test
    @DisplayName("compareTo con clave Integer: orden numérico correcto")
    void testCompareToWithIntegerKey() {
        Association<Integer, String> a1 = new Association<>(1, "uno");
        Association<Integer, String> a2 = new Association<>(5, "cinco");

        assertTrue(a1.compareTo(a2) < 0);
        assertTrue(a2.compareTo(a1) > 0);
        assertEquals(0, a1.compareTo(new Association<>(1, "one")));
    }

    @Test
    @DisplayName("compareTo ignora el valor: solo compara por clave")
    void testCompareToIgnoresValue() {
        Association<String, String> a1 = new Association<>("house", "casa");
        Association<String, String> a2 = new Association<>("house", "completamente diferente");

        assertEquals(0, a1.compareTo(a2));
    }

    // ===================== TO STRING =====================

    @Test
    @DisplayName("toString produce el formato (clave, valor)")
    void testToStringFormat() {
        Association<String, String> assoc = new Association<>("house", "casa");

        assertEquals("(house, casa)", assoc.toString());
    }

    @Test
    @DisplayName("toString con valor null muestra 'null'")
    void testToStringWithNullValue() {
        Association<String, String> assoc = new Association<>("house", null);

        assertEquals("(house, null)", assoc.toString());
    }

    @Test
    @DisplayName("toString con clave Integer produce formato correcto")
    void testToStringWithIntegerKey() {
        Association<Integer, String> assoc = new Association<>(7, "siete");

        assertEquals("(7, siete)", assoc.toString());
    }
}