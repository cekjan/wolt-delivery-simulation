package model;

import observer.Observer;
import observer.Subject;
import strategy.Placanje;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;
/**
 * Predstavlja subjekta u Observer sablonu
 * Upravlja procesom narucivanja, kalkulacijom cena i obavestavanjem o promeni statusa
 **/
public class Porudzbina implements Subject {
    private int porudzbinaId;
    private Date date;
    private String status;
    private List<Observer> observers = new ArrayList<>();
    private double ukupnaCena;
    private Placanje placanje;
    private List<StavkaPorudzbine> stavke = new ArrayList<>();

    public Porudzbina(int id, List<Artikal> artikliIzKorpe) {
        this.porudzbinaId = id;
        this.date = new Date();
        this.status = "KREIRANA";
        for (Artikal a : artikliIzKorpe) {
            StavkaPorudzbine sp = new StavkaPorudzbine(a, 1);
            stavke.add(sp);
            this.ukupnaCena += sp.getPodIznos();
        }
    }
    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
        notifyObservers();
    }

    public void obradiPorudzbinu(){
        System.out.println("Sistemn: Porudzbina #" + porudzbinaId + " se obradjuje.");
    }
    public void otkaziPorudzbinu(){
        setStatus("OTKAZANA");
    }

    /**
     * Implementacija Subject interfejsa
     **/
    @Override
    public void attach(Observer o){
        observers.add(o);
    }
    @Override
    public void detach(Observer o){
        observers.remove(o);
    }

    /**
     * Prolazi kroz listu posmatraca i poziva update metodu
     **/
    @Override
    public void notifyObservers(){
        for (Observer o : observers) o.update(status);
    }

    public double getUkupnaCena() {
        return ukupnaCena;
    }
}