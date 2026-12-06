package model;

import org.junit.Test;

import static org.junit.Assert.*;

public class KorpaTest {

    @Test
    public void testSumaKorpe() {
        Korpa korpa = new Korpa();
        Artikal a1 = new Artikal(1, "Burger", 500.0, "Sa svim prilozima");
        Artikal a2 = new Artikal(2, "Coca Cola", 200.0, "0.5l");

        korpa.dodajStavku(a1);
        korpa.dodajStavku(a2);

        assertEquals(700.0, korpa.getTrenutnaSuma(), 0.0);
    }

    @Test
    public void testPraznaKorpa() {
        Korpa korpa = new Korpa();
        assertEquals(0.0, korpa.getTrenutnaSuma(), 0.0);
    }
}