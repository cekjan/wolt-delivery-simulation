package model;

import java.util.ArrayList;
import java.util.List;
/**
 * Privremeno skladistenje artikala pre kreiranja porudzbine
 * Upravlja kalkukacijom sume i listom odabranih artikla
 **/
public class Korpa {
    private int korpaId;
    private double trenutnaSuma;
    private List<Artikal> stavke = new ArrayList<>();

    public void dodajStavku(Artikal a){
        stavke.add(a);
        trenutnaSuma += a.getCena();
    }

    public void obrisiStavku(Artikal a){
        if (stavke.remove(a)) trenutnaSuma -= a.getCena();
    }

    public void isprazniKorpu(){
        stavke.clear();
        trenutnaSuma = 0;
    }

    public double getTrenutnaSuma() {
        return trenutnaSuma;
    }

    public List<Artikal> getStavke() {
        return stavke;
    }
}
