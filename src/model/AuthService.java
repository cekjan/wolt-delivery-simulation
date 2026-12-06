package model;

public class AuthService {

    public boolean autentifikacija(Korisnik k, String email, String lozinka){
        if (k.getEmail().equals(email) && k.getLozinka().equals(lozinka)){
            System.out.println("Korisnik " + k.getIme() + " uspesno ulogovan.");
            return true;
        }
        System.out.println("Neuspesna prijava.");
        return false;
    }
}
