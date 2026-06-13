public abstract class Osoba {
    private String imie;
    private String email;

    public Osoba(String imie, String email) {
        this.imie = imie;
        this.email = email;
    }

    public String getImie() { return imie; }
    public String getEmail() { return email; }


    public abstract void wyswietlUprawnienia();
}