package model;

import java.util.ArrayList;
import java.util.List;
/**
 * Zaduzen za optimizaciju rute i kurira na terenu
 **/
public class LogistickiModul {
    private String ruta;
    private int procenjenovreme;
    private List<Kurir> kuriri = new ArrayList<>();
    private Kurir dodeljeniKurir;

    public void kalkulacijaRute(){
        System.out.println("Logistika: Ruta je optimizovana (5.4km)");
    }

    /**
     * Interakcija izmedju logistickog modula i entiteta Kurir
     **/
    public void dodeliKurira(Kurir k){
        this.dodeljeniKurir = k;
        System.out.println("Logistika: Kurir " + k.getIme() + " je zaduzen za dostavu.");
    }
}
