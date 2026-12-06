package model;

import org.junit.Test;

import static org.junit.Assert.*;

public class AutentifikacijaTest {

    @Test
    public void testUspesnaAutentifikacija() {
        Kupac kupac = new Kupac(1, "jana.kostic.5937@metropolitan.ac.rs", "12345", "Jana", "Kostic", "Nis", "060");

        AuthService authService = new AuthService();

        boolean rezultat = authService.autentifikacija(kupac, "jana.kostic.5937@metropolitan.ac.rs", "12345");

        assertTrue("Autentifikacija bi trebala da uspe sa tacnim podacima", rezultat);
    }

    @Test
    public void testNeuspesnaAutentifikacija() {
        Kupac kupac = new Kupac(1, "jana.kostic.5937@metropolitan.ac.rs", "12345", "Jana", "Kostic", "Nis", "060");

        AuthService authService = new AuthService();

        boolean rezultat = authService.autentifikacija(kupac, "jana.kostic.5937@metropolitan.ac.rs", "54321");

        assertFalse("Autentifikacija ne sme da uspe sa pogresnom lozinkom", rezultat);
    }

    @Test
    public void testNeuspesanEmail() {
        Kupac kupac = new Kupac(1, "jana.kostic.5937@metropolitan.ac.rs", "12345", "Jana", "Kostic", "Nis", "060");
        AuthService authService = new AuthService();

        boolean rezultat = authService.autentifikacija(kupac, "pogresan@email.com", "12345");

        assertFalse("Autentifikacija ne sme da uspe sa pogresnim emailom", rezultat);
    }
}