package model;

/**
 * Koristi se za definisanje podataka o proizvodima iz kataloga partnera.
 **/

public class Artikal {
    private int artikalId;
    private String naziv;
    private double cena;
    private String opis;

    public Artikal(int artikalId, String naziv, double cena, String opis) {
        this.artikalId = artikalId;
        this.naziv = naziv;
        this.cena = cena;
        this.opis = opis;
    }

    public String getDetaljiArtikla()
    {
        return naziv + " - " + opis + " (" + cena + " RSD)";
    }

    public String getNaziv() {
        return naziv;
    }

    public double getCena() {
        return cena;
    }
}
