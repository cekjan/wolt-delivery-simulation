package model;
/**
 * Predstavlja pojedinacni red unutar jedne porudzbine
 * Povezuje artikal sa kolicinom i vrsi automatski obracun podiznosa
 **/
public class StavkaPorudzbine {
    private int kolicina;
    private double podIznos;
    private Artikal artikal;

    public StavkaPorudzbine(Artikal a, int kol) {
        this.artikal = a;
        this.kolicina = kol;
        obracunajPodIznos();
    }

    public void obracunajPodIznos(){
        this.podIznos = artikal.getCena() * kolicina;
    }

    public double getPodIznos() {
        return podIznos;
    }
}
