package model;
/**
 * Nasledjuje apstraktnu klasu Korisnik
 * Akter koji je zaduzen za logistiku i dostavu porudzbina
 **/
public class Kurir extends Korisnik{
    private String tipVozila;
    private boolean dostupan;

    public Kurir(int id, String email, String lozinka, String ime, String prezime, String vozilo) {
        super(id, email, lozinka, ime, prezime);
        this.tipVozila = vozilo;
        this.dostupan = true;
    }

    public void azurirajLokaciju(String lokacija){
        System.out.println("Kurir " + ime + " je promenio lokaciju na mapi. ");
    }
    public void potvrdiDostavu(){
        System.out.println("Kurir: Hrana je uruucena kupcu.");
    }

}
