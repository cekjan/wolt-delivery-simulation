package model;

import org.junit.Test;

import static org.junit.Assert.*;
import strategy.GotovinaPlacanje;
import strategy.PaymentStrategy;
import strategy.Placanje;
import strategy.RezultatPlacanja;

import java.util.ArrayList;

public class PlacanjeTest {

    @Test
    public void testPlacanjePouzece() {

        Artikal a = new Artikal(10, "Pica", 800.0, "Peperoni");
        ArrayList<Artikal> lista = new ArrayList<>();
        lista.add(a);

        Porudzbina porudzbina = new Porudzbina(505, lista);

        PaymentStrategy gotovina = new GotovinaPlacanje(1000.0);
        Placanje proces = new Placanje(gotovina, porudzbina.getUkupnaCena());

        RezultatPlacanja ishod = proces.pokreniPlacanje();

        assertNotNull("Rezultat placanja ne sme biti null", ishod);
        assertTrue("Naplata pouzecem bi trebala biti uspesna", ishod.isUspesna());

        assertNotNull("Poruka o ishodu bi trebala postojati", ishod.getPoruka());

        assertEquals(800.0, porudzbina.getUkupnaCena(), 0.0);

        porudzbina.setStatus("POTVRDJENO");
        assertEquals("POTVRDJENO", porudzbina.getStatus());
    }
}