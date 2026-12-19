package com.exemple;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class CalculatriceTest {

    private final Calculatrice calc = new Calculatrice();

    @Test
    void additionDeuxEntiers() {
        assertEquals(6, calc.additionner(2, 3));
    }

    @Test
    void multiplicationDeuxEntiers() {
        assertEquals(12, calc.multiplier(3, 4));
    }
}
