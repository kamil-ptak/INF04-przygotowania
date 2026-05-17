import java.time.LocalDate;

/**
 * Klasa Egzaminator z automatycznym generowaniem ID i pełną dokumentacją.
 */
public class Egzaminator {
    private static int licznik = 0;
    private final int id;
    private String imie;
    private String nazwisko;
    private Specjalizacja specjalizacja;

    /**
     * Konstruktor automatycznie zwiększający globalny licznik.
     */
    public Egzaminator(String imie, String nazwisko, Specjalizacja specjalizacja) {
        licznik++;
        this.id = licznik;
        this.imie = imie;
        this.nazwisko = nazwisko;
        this.specjalizacja = specjalizacja;
    }

    /**
     * Statyczny getter pozwalający sprawdzić stan licznika bez tworzenia obiektu.
     *
     * @return Aktualna wartość globalnego licznika
     */
    public static int getLicznik() {
        return licznik;
    }

    /**
     * Wyświetla sformatowane dane egzaminatora.
     */
    public void wyswietlDane() {
        String daneOsobowe = imie + " " + nazwisko;
        // %-20s rezerwuje 20 znaków na imię i nazwisko, wyrównując kreski pionowe
        System.out.println(String.format("[ID:%03d] %-20s | %s",
                id,
                daneOsobowe,
                specjalizacja.getSformatowanaNazwa()));
    }

    public int getId() { return id; }
}