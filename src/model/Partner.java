package model;

import java.util.ArrayList;
import java.util.List;
/**
 * Entitet restorana/prodavnice
 * Upravlja katalogom artikala i informacijama o objektu
 **/
public class Partner {
    private int partnerId;
    private String naziv;
    private String lokacija;
    private String kategorija;
    private List<Artikal> artikli = new ArrayList<>();

    public Partner(int id, String naziv, String lokacija, String kategorija) {
        this.partnerId = id;
        this.naziv = naziv;
        this.lokacija = lokacija;
        this.kategorija = kategorija;
    }

    public void prikaziMeni(){
        System.out.println("Meni restorana " + naziv + ":");
        for (Artikal a : artikli) System.out.println("- " + a.getDetaljiArtikla());
    }

    public void dodajArtikal(Artikal a){
        artikli.add(a);
    }
}
