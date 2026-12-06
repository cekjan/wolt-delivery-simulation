import exception.InvalidOrderException;
import exception.PaymentFailedException;
import model.*;
import strategy.KarticaPlacanje;
import strategy.PaymentStrategy;
import strategy.Placanje;
import strategy.RezultatPlacanja;

/**
 * Glavna klasa
 * Simuliranje jedne porudzbine
 **/
public class Main {
    public static void main(String[] args) {
        System.out.println("-- Wolt Platforma --\n");

        // Kreiranje kupaca i artikala
        Kupac kupac = new Kupac(1, "jana.kostic.5937@metropolitan.ac.rs", "janak1010", "Jana","Kostic","Bulevar Primer 10","0661234145");
        Partner restoran = new Partner(101, "Wolt Burgeri", "Centar", "Brza hrana");
        Kurir kurir = new Kurir(500,"pavle@wolt.com", "kurir12345", "Pavle","Mancic","Skuter");

        Artikal a1 = new Artikal(1, "Cheeseburger",650, "Junetina, sir, salata");
        Artikal a2 = new Artikal(2, "Pomfrit", 200,"Przeni pomfrit sa zacinima");
        restoran.dodajArtikal(a1);
        restoran.dodajArtikal(a2);

        // Katalog i Korpa
        System.out.println("-- 1. Pretraga i korpa --");
        kupac.pogledajKorpu();
        restoran.prikaziMeni();

        Korpa korpa = new Korpa();
        kupac.dodajUKorpu(a1, korpa);
        kupac.dodajUKorpu(a2, korpa);

        System.out.println("-- Provera identiteta --");
        AuthService authService = new AuthService();

        String unetiEmail = "jana.kostic.5937@metropolitan.ac.rs";
        String unetaLozinka = "janak1010";

        if (!authService.autentifikacija(kupac, unetiEmail, unetaLozinka)) {
            System.err.println("Neispravni podaci. Pristup odbijen.");
            return;
        }
        System.out.println("Korisnik uspesno verifikovan.\n");

        System.out.println("Trenutna suma u korpi: " +korpa.getTrenutnaSuma() + " din\n");

        // Kreiranje porudzbine i Placanje

        System.out.println("-- 2. Porudzbina i placanje --");
        try {
            if (korpa.getStavke().isEmpty()){
                throw new InvalidOrderException("Greska: Nemoguce napraviti porudzbinu sa praznom korpom.");
            }

            Porudzbina porudzbina = new Porudzbina(1001, korpa.getStavke());
            System.out.println("Porudzbina #" + 1001 + " kreirana.Ukupno za uplatu: " + porudzbina.getUkupnaCena() +" din.");

            // Izbor strategije plaćanja

            PaymentStrategy kartica = new KarticaPlacanje("1234-5678-9101-2345", "Jana Kostic", "123");
            Placanje procesPlacanja = new Placanje(kartica, porudzbina.getUkupnaCena());

            RezultatPlacanja ishod = procesPlacanja.pokreniPlacanje();

            if (!ishod.isUspesna()){
                throw new PaymentFailedException("Odbijena transakcija.");
            }

            porudzbina.setStatus("PLACENO");

            // Logistika i Observer

            System.out.println("\n -- 3. Logistika i notifikacije --");

            // Kupac se pretplacuje na porudžbinu
            KupacNotifier notifier = new KupacNotifier(kupac);
            notifier.subscribe(porudzbina);

            LogistickiModul logistika = new LogistickiModul();
            logistika.kalkulacijaRute();
            logistika.dodeliKurira(kurir);

            // Kretanje kroz statuse
            Thread.sleep(1000); // Pauza
            porudzbina.setStatus("U PRIPREMI");

            Thread.sleep(1000);
            porudzbina.setStatus("PREUZETO OD STRANE KURIRA");

            Thread.sleep(1000);
            kurir.potvrdiDostavu();
            porudzbina.setStatus("DOSTAVLJENO");

        } catch (InvalidOrderException | PaymentFailedException e) {
            System.err.println("ZAUSTAVLJANJE PROCESA: " + e.getMessage());
        } catch (InterruptedException e) {
            System.err.println("Doslo je do greske.");
        }
    }
}