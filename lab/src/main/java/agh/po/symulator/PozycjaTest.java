package agh.po.symulator;

import static org.junit.jupiter.api.Assertions.*;

class PozycjaTest {

    @org.junit.jupiter.api.Test
    void testprzemiesc1() {
        Pozycja p = new Pozycja(0,0);
        Pozycja cel = new Pozycja(30,40);

        p.przemiesc(0.1,100, cel);

        assertEquals(6, p.getX());
    }

    @org.junit.jupiter.api.Test
    void testprzemiesc2() {
        Pozycja p = new Pozycja(10,10);
        Pozycja cel = new Pozycja(30,40);

        p.przemiesc(0.1,100, cel);

        assertEquals(6, p.getX());
    }

    @org.junit.jupiter.api.Test
    void testprzemiesc3() {
        Pozycja p = new Pozycja(0,0);
        Pozycja cel = new Pozycja(30,40);

        p.przemiesc(0.1,100, cel);

        assertEquals(6, p.getX());
    }
}