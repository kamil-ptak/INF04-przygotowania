import java.util.Random;

/**
 * Klasa testowa realizująca sprawdzenie poprawności działania algorytmu sortowania.
 * Kod stanowi fragment programu głównego umieszczony w osobnym pliku testowym.
 */
class test {
    /**
     * Główna metoda testowa weryfikująca poprawność sortowania bąbelkowego
     * dla liczb pseudolosowych z przedziału 0..1000.
     * * @param args Argumenty linii poleceń
     */
    public static void main(String[] args) {
        int[] tablicaTestowa = new int[100];
        Random random = new Random();

        for (int i = 0; i < tablicaTestowa.length; i++) {
            tablicaTestowa[i] = random.nextInt(1001);
        }

        System.out.println("--- URUCHOMIENIE TESTU AUTOMATYCZNEGO ---");

        sortujBabelkowo(tablicaTestowa);

        boolean czyPosortowane = true;
        for (int i = 0; i < tablicaTestowa.length - 1; i++) {
            if (tablicaTestowa[i] > tablicaTestowa[i + 1]) {
                czyPosortowane = false;
                break;
            }
        }

        if (czyPosortowane) {
            System.out.println("WYNIK TESTU: POZYTYWNY (Algorytm prawidłowo posortował liczby rosnąco)");
        } else {
            System.out.println("WYNIK TESTU: NEGATYWNY (Wykryto błąd, tablica nie jest posortowana!)");
        }
    }

    /**
     * Funkcja sortująca poddana testowi jednostkowemu.
     * * @param tablica Tablica liczb całkowitych do posortowania
     */
    public static void sortujBabelkowo(int[] tablica) {
        int rozmiar = tablica.length;
        for (int i = 0; i < rozmiar - 1; i++) {
            for (int j = 0; j < rozmiar - i - 1; j++) {
                if (tablica[j] > tablica[j + 1]) {
                    int temp = tablica[j];
                    tablica[j] = tablica[j + 1];
                    tablica[j + 1] = temp;
                }
            }
        }
    }
}