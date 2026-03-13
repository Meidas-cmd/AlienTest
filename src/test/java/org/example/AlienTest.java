package org.example;

import static org.junit.jupiter.api.Assertions.*;

class AlienTest {
        static Alien a1 = new Alien("Zorg", "MARS01");
        static Alien a2 = new Alien("Xenomorph", "LV426");
        static Alien a3 = new Alien("Zorg", "MARS01");




    @org.junit.jupiter.api.Test
    void getName() {
        assertEquals("Zorg",a1.getName());
    }

    @org.junit.jupiter.api.Test
    void setName() {
        a1.setName("Xenomorph");
        org.junit.jupiter.api.Assertions.assertEquals("Xenomorph", a1.getName(), "El nombre debería haber cambiado a Xenomorph");
    }

    @org.junit.jupiter.api.Test
    void getPlanetId() {
        assertEquals("MARS01",a1.getPlanetId());
    }

    @org.junit.jupiter.api.Test
    void setPlanetId() {
        a1.setPlanetId("LV426");
        org.junit.jupiter.api.Assertions.assertEquals("LV426", a1.getPlanetId());
    }

    @org.junit.jupiter.api.Test
    void testEquals() {
        org.junit.jupiter.api.Assertions.assertTrue(a1.equals(a2), "Los aliens con el mismo planetId deberían ser iguales");
    }

    @org.junit.jupiter.api.Test
    void testToString() {
        String esperado = "Zorg MARS01";

        org.junit.jupiter.api.Assertions.assertEquals(esperado, a1.toString());
    }
    @org.junit.jupiter.api.Test
    void testConstructorNotNull() {
        Alien a1 = new Alien("Zorg", "MARS01");
        org.junit.jupiter.api.Assertions.assertNotNull(a1);
    }
}