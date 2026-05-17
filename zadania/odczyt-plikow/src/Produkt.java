/**
 * Klasa reprezentująca produkt wraz z mechanizmem generowania etykiet magazynowych.
 */
public class Produkt {
    private String nazwa;
    private double cena;
    private int ilosc;
    private String kodPartii;

    /**
     * Konstruktor tworzący obiekt produktu.
     *
     * @param nazwa     Nazwa produktu
     * @param cena      Cena jednostkowa produktu
     * @param ilosc     Ilość sztuk na stanie
     * @param kodPartii 11-cyfrowy kod partii
     */
    public Produkt(String nazwa, double cena, int ilosc, String kodPartii) {
        this.nazwa = nazwa;
        this.cena = cena;
        this.ilosc = ilosc;
        this.kodPartii = kodPartii;
    }

    /**
     * Generuje skróconą etykietę magazynową według dwuetapowego algorytmu.
     * Krok 1: Usunięcie sąsiadujących duplikatów znaków.
     * Krok 2: Zamiana samogłosek na gwiazdki.
     *
     * @return Skrócony ciąg znaków reprezentujący etykietę
     */
    public String generujEtykiete() {
        StringBuilder sb = new StringBuilder();

        for (int i = 0; i < nazwa.length(); i++) {
            char c = nazwa.charAt(i);
            if (sb.length() == 0 || c != sb.charAt(sb.length() - 1)) {
                sb.append(c);
            }
        }

        String bezDuplikatow = sb.toString();
        return bezDuplikatow.replaceAll("(?i)[aeiouąęó]", "*");
    }

    /**
     * Oblicza sumę kontrolną dla pierwszych 10 cyfr kodu partii przy użyciu wag.
     *
     * @return Wartość sumy kontrolnej
     */
    private int obliczSumeKontrolna() {
        int[] wagi = {1, 3, 7, 9, 1, 3, 7, 9, 1, 3};
        int suma = 0;
        for (int i = 0; i < 10; i++) {
            suma += (kodPartii.charAt(i) - '0') * wagi[i];
        }
        return suma;
    }

    /**
     * Weryfikuje autentyczność kodu partii na podstawie algorytmu cyfry kontrolnej.
     *
     * @return true, jeśli 11. cyfra kodu jest poprawna; w przeciwnym razie false
     */
    public boolean czyKodPoprawny() {
        if (kodPartii == null || kodPartii.length() != 11) {
            return false;
        }

        int suma = obliczSumeKontrolna();
        int reszta = suma % 10;
        int oczekiwanaCyfraKontrolna = (reszta == 0) ? 0 : 10 - reszta;
        int rzeczywistaCyfraKontrolna = kodPartii.charAt(10) - '0';

        return oczekiwanaCyfraKontrolna == rzeczywistaCyfraKontrolna;
    }

    /** @return Nazwa produktu */
    public String getNazwa() { return nazwa; }

    /** @return Cena produktu */
    public double getCena() { return cena; }

    /** @return Ilość sztuk produktu */
    public int getIlosc() { return ilosc; }

    /** @return Pełny kod partii produktu */
    public String getKodPartii() { return kodPartii; }
}