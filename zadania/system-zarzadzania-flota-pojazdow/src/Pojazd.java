import java.time.LocalDate;

/**
 * Klasa reprezentująca pojazd w firmie leasingowej.
 * Zapewnia pełną hermetyzację oraz walidację danych wejściowych.
 */
public class Pojazd {
    private String numerRejestracyjny;
    private String rodzajPojazdu;
    private int rokProdukcji;
    private double przebieg;

    /**
     * Konstruktor inicjalizujący obiekt pojazdu wraz z pełną walidacją pól.
     *
     * @param numerRejestracyjny Numer rejestracyjny pojazdu
     * @param rodzajPojazdu      Rodzaj pojazdu (osobowy, dostawczy, motocykl)
     * @param rokProdukcji       Rok produkcji (od 1900 do roku bieżącego)
     * @param przebieg           Przebieg pojazdu (wartość nieujemna)
     */
    public Pojazd(String numerRejestracyjny, String rodzajPojazdu, int rokProdukcji, double przebieg) {
        this.numerRejestracyjny = numerRejestracyjny;

        if (rodzajPojazdu.equals("osobowy") || rodzajPojazdu.equals("dostawczy") || rodzajPojazdu.equals("motocykl")) {
            this.rodzajPojazdu = rodzajPojazdu;
        } else {
            System.out.println("BŁĄD: Nieprawidłowy rodzaj pojazdu: " + rodzajPojazdu);
            this.rodzajPojazdu = "nieznany";
        }

        int obecnyRok = LocalDate.now().getYear();
        if (rokProdukcji >= 1900 && rokProdukcji <= obecnyRok) {
            this.rokProdukcji = rokProdukcji;
        } else {
            System.out.println("BŁĄD: Rok produkcji " + rokProdukcji + " jest nieprawidłowy.");
            this.rokProdukcji = 1900;
        }

        setPrzebieg(przebieg);
    }

    /**
     * Sprawdza, czy pojazd kwalifikuje się do serwisu.
     * Warunek: wiek powyżej 5 lat lub przebieg powyżej 20 000 km.
     *
     * @return true, jeśli pojazd wymaga serwisu; w przeciwnym razie false
     */
    public boolean czyWymagaSerwisu() {
        int obecnyRok = LocalDate.now().getYear();
        int roznicaLat = obecnyRok - rokProdukcji;

        return roznicaLat > 5 || przebieg > 20000;
    }

    /**
     * Zwraca tekstowy opis pojazdu zgodny z wymaganym wzorcem wyjściowym.
     *
     * @return Sformatowany ciąg znaków z danymi pojazdu i statusem serwisu
     */
    @Override
    public String toString() {
        String statusSerwisu = czyWymagaSerwisu() ? "TAK" : "NIE";
        return "[" + numerRejestracyjny + "] " + rodzajPojazdu + ", " +
                rokProdukcji + "r., " + przebieg + " km — SERWIS: " + statusSerwisu;
    }

    /**
     * Modyfikuje przebieg pojazdu po uprzedniej walidacji wartości.
     *
     * @param przebieg Nowy przebieg pojazdu (musi być większy lub równy 0)
     */
    public void setPrzebieg(double przebieg) {
        if (przebieg < 0) {
            System.out.println("BŁĄD: Przebieg nie może być ujemny.");
        } else {
            this.przebieg = przebieg;
        }
    }

    /** @return Numer rejestracyjny pojazdu */
    public String getNumerRejestracyjny() { return numerRejestracyjny; }

    /** @return Rodzaj pojazdu */
    public String getRodzajPojazdu() { return rodzajPojazdu; }

    /** @return Rok produkcji pojazdu */
    public int getRokProdukcji() { return rokProdukcji; }

    /** @return Aktualny przebieg pojazdu */
    public double getPrzebieg() { return przebieg; }
}