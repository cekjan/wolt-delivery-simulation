package strategy;
/**
 * Implementira PaymentStrategy
 * Konkretna strategija za karticno placanje
 **/
public class KarticaPlacanje implements PaymentStrategy{
    private String brojKartice;
    private String vlasnik;

    public KarticaPlacanje(String brojKartice, String vlasnik, String cvv) {
        this.brojKartice = brojKartice;
        this.vlasnik = vlasnik;
    }

    @Override
    public void izvrsiNaplatu(double iznos){
        System.out.println("Sistem: Naplata iznosa od " + iznos + " din sa kartice korisnika " + vlasnik + " uspesno izvrsena.");
    }
}
