package strategy;
/**
 * Implementira PaymentStrategy
 * Konkretna strategija za gotovinsko placanje
 **/
public class GotovinaPlacanje implements PaymentStrategy{
    private double iznosZaKusur;

    public GotovinaPlacanje(double iznosZaKusur) {
        this.iznosZaKusur = iznosZaKusur;
    }

    @Override
    public void izvrsiNaplatu(double iznos){
        System.out.println("Sistem: Pripremljena naplata gotovinom. Iznos: " + iznos + " din. Kurir treba da ponese kusur za: " + iznosZaKusur + " din.");
    }
}
