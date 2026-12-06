package strategy;
/**
 * Sluzi kao kontekst u Strategy sablonu
 * Omogucava izvrsavanje naplate
 **/
public class Placanje {
    private PaymentStrategy strategy;
    private double iznos;

    public Placanje(PaymentStrategy strategy, double iznos) {
        this.strategy = strategy;
        this.iznos = iznos;
    }

    public RezultatPlacanja pokreniPlacanje(){
        try {
            strategy.izvrsiNaplatu(iznos);
            return new RezultatPlacanja(true, "Transakcija uspesna");
        }catch (Exception e){
            return new RezultatPlacanja(false, "Neuspesna naplata: " + e.getMessage());
        }
    }

}
