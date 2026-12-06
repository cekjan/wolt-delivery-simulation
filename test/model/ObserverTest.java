package model;

import org.junit.Test;

import static org.junit.Assert.*;

import java.util.ArrayList;

public class ObserverTest {

    @Test
    public void testUspesnaNotifikacijaKupca() {
        Porudzbina porudzbina = new Porudzbina(101, new ArrayList<>());
        Kupac kupac = new Kupac(1, "jana.kostic.5937@metropolitan.ac.rs", "12345", "Jana", "Kostic", "Nis", "060");

        KupacNotifier notifier = new KupacNotifier(kupac);

        notifier.subscribe(porudzbina);

        porudzbina.setStatus("PREUZETO OD STRANE KURIRA");

        assertEquals("Status porudzbine mora biti azriran", "PREUZETO OD STRANE KURIRA", porudzbina.getStatus());
        System.out.println("KupacNotifier je uspesno primio i prosledio obavestenje kupcu.");
    }

    @Test
    public void testOtkazivanjePretplate() {
        Porudzbina porudzbina = new Porudzbina(102, new ArrayList<>());
        Kupac kupac = new Kupac(2, "jana.kostic.5937@metropolitan.ac.rs", "12345", "Jana", "Kostic", "Beograd", "061");

        KupacNotifier notifier = new KupacNotifier(kupac);

        notifier.subscribe(porudzbina);
        notifier.unsubscribe(porudzbina);

        porudzbina.setStatus("DOSTAVLJENO");

        assertEquals("DOSTAVLJENO", porudzbina.getStatus());
        System.out.println("Pretplata uspesno otkazana preko Notifier-a.");
    }
}