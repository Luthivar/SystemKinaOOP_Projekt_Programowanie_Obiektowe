public class Klient extends Osoba {
    private boolean posiadaZnizkeStudencka;

    public Klient(String imie, String email, boolean posiadaZnizkeStudencka) {
        super(imie, email);
        this.posiadaZnizkeStudencka = posiadaZnizkeStudencka;
    }

    public boolean czyMaZnizke() { return posiadaZnizkeStudencka; }

    @Override
    public void wyswietlUprawnienia() {
        System.out.println("Rola: Klient. Uprawnienia: Przeglądanie filmów, rezerwacja miejsc.");
    }
}