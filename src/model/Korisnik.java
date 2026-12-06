package model;

import observer.Observer;
import observer.Subject;
/**
 * Apstraktna klasa sa atributima za zajednicki tip korisnika
 *
 **/
public abstract class Korisnik {
    protected int korisnikId;
    protected String email;
    protected String lozinka;
    protected String ime;
    protected String prezime;

    public Korisnik(int korisnikId, String email, String lozinka, String ime, String prezime) {
        this.korisnikId = korisnikId;
        this.email = email;
        this.lozinka = lozinka;
        this.ime = ime;
        this.prezime = prezime;
    }

    public int getKorisnikId() {
        return korisnikId;
    }

    public String getIme() {
        return ime;
    }

    public String getLozinka() {
        return lozinka;
    }

    public String getEmail() {
        return email;
    }
}
