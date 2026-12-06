package model;
/**
 * Nasledjuje apstraktnu klasu Korisnik
 * Predstavlja korisnika koji upravlja ponudama i narudzbinama
 **/
public class Prodavac extends Korisnik{
    private String PIB;
    private String nazivFirme;

    public Prodavac(int korisnikId, String email, String lozinka, String ime, String prezime, String PIB, String nazivFirme) {
        super(korisnikId, email, lozinka, ime, prezime);
        this.PIB = PIB;
        this.nazivFirme = nazivFirme;
    }

    public void azurirajInventar(){
        System.out.println("Prodavac " + nazivFirme + " azurira cene i dostupnost.");
    }
    public void prihvatiPorudzbinu(){
        System.out.println("Prodavac: Porudžbina prihvaćena, kreće priprema hrane.");
    }
}
