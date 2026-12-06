package model;
/**
 * Nasleđuje apstraktnu klasu Korisnik
 * Predstavlja posmatraca koji prima notifikacije.
 */
public class Kupac extends Korisnik {
    private String adresaDostave;
    private String brojTelefona;

    public Kupac(int korisnikId, String email, String lozinka, String ime, String prezime, String adresaDostave, String brojTelefona) {
        super(korisnikId, email, lozinka, ime, prezime);
        this.adresaDostave = adresaDostave;
        this.brojTelefona = brojTelefona;
    }

    public void pogledajKorpu(){
        System.out.println(ime + "pregleda katalog proizvoda...");
    }
    public void dodajUKorpu(Artikal a, Korpa k){
        k.dodajStavku(a);
    }
    public void napraviPorudzbinu(){
        System.out.println("Sistem: Kreiranje porudzbine na adresu: " + adresaDostave);
    }
}
