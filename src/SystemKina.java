import java.util.Scanner;

public class SystemKina implements Rezerwowalny {
    private String tytulFilmu;
    private boolean[] miejsca; // false = wolne, true = zajęte
    private final double CENA_BAZOWA = 25.0;

    public SystemKina(String tytulFilmu, int liczbaMiejsc) {
        this.tytulFilmu = tytulFilmu;
        this.miejsca = new boolean[liczbaMiejsc];
    }

    @Override
    public boolean zarezerwujMiejsce(int numerMiejsca) {
        if (numerMiejsca < 1 || numerMiejsca > miejsca.length) {
            System.out.println("Błąd: Nie ma takiego miejsca!");
            return false;
        }
        if (miejsca[numerMiejsca - 1]) {
            System.out.println("Błąd: Miejsce " + numerMiejsca + " jest już zajęte.");
            return false;
        }
        miejsca[numerMiejsca - 1] = true;
        return true;
    }

    @Override
    public void wyswietlStanMiejsc() {
        System.out.print("\nStan miejsc na film '" + tytulFilmu + "': [ ");
        for (int i = 0; i < miejsca.length; i++) {
            System.out.print((i + 1) + ":" + (miejsca[i] ? "X" : "_") + " ");
        }
        System.out.println("]");
    }

    public double obliczCene(Klient klient) {
        return klient.czyMaZnizke() ? CENA_BAZOWA * 0.5 : CENA_BAZOWA;
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        SystemKina kino = new SystemKina("Incepcja", 5);

        System.out.println("=== Witaj w Systemie Rezerwacji Kina ===");
        System.out.print("Podaj swoje imię: ");
        String imie = scanner.nextLine();
        System.out.print("Czy jesteś studentem? (tak/nie): ");
        boolean jestStudentem = scanner.nextLine().equalsIgnoreCase("tak");

        Klient klient = new Klient(imie, "kontakt@szkola.pl", jestStudentem);
        klient.wyswietlUprawnienia();

        while (true) {
            kino.wyswietlStanMiejsc();
            System.out.print("\nPodaj numer miejsca do rezerwacji (lub 0 aby wyjść): ");
            int wybor = scanner.nextInt();

            if (wybor == 0) {
                System.out.println("Dziękujemy za skorzystanie z systemu, " + klient.getImie() + "!");
                break;
            }

            if (kino.zarezerwujMiejsce(wybor)) {
                System.out.println("Sukces! Zarezerwowano miejsce nr " + wybor);
                System.out.println("Do zapłaty: " + kino.obliczCene(klient) + " PLN");
            }
        }
        scanner.close();
    }
}