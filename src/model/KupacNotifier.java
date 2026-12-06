package model;

import observer.Observer;
import observer.Subject;

public class KupacNotifier implements Observer {
    private Kupac kupac;

    public KupacNotifier(Kupac kupac) {
        this.kupac = kupac;
    }

    public void subscribe(Subject subject){
        subject.attach(this);
    }

    public void unsubscribe(Subject subject){
        subject.detach(this);
    }

    /**
     * Metoda iz Observer-a
     * Kada subject javi promenu, notifier salje informacije kupcu
     **/
    @Override
    public void update(String status){
        System.out.println("Obavestenja za kupca " + kupac.getIme() + ": Status vase porudzbine je promenjen u -" + status + "-.");
    }

    public Korisnik getKupac() {
        return kupac;
    }
}
