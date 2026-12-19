package org.dclic.calculatrice;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import org.junit.jupiter.api.Test;

class CalculatriceTest {

    private final Calculatrice calc = new Calculatrice();

    @Test
    void additionDeDeuxEntiers() {
        assertEquals(6, calc.additionner(2, 3));
    }

    @Test
    void soustractionDeDeuxEntiers() {
        assertEquals(-1, calc.soustraire(2, 3));
    }

    @Test
    void multiplicationDeDeuxEntiers() {
        assertEquals(12, calc.multiplier(3, 4));
    }

    @Test
    void divisionDecimale() {
        assertEquals(2.5, calc.diviser(10, 4), 1e-9);
    }

    @Test
    void divisionParZeroRefusee() {
        assertThrows(IllegalArgumentException.class, () -> calc.diviser(1, 0));
    }
}
