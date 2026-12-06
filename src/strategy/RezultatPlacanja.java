package strategy;

public class RezultatPlacanja {
    private boolean uspesna;
    private String poruka;

    public RezultatPlacanja(boolean uspesna, String poruka) {
        this.uspesna = uspesna;
        this.poruka = poruka;
    }

    public boolean isUspesna() {
        return uspesna;
    }

    public String getPoruka() {
        return poruka;
    }
}
