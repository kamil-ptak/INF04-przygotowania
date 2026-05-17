import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;

/**
 * Klasa główna odpowiedzialna za zarządzanie flotą pojazdów
 * oraz generowanie raportów serwisowych.
 */
public class Main {

    /**
     * Główna metoda uruchomieniowa programu. Tworzy kolekcję,
     * sortuje ją i przekazuje do raportu.
     *
     * @param args Argumenty linii poleceń
     */
    public static void main(String[] args) {
        ArrayList<Pojazd> flota = new ArrayList<>();

        flota.add(new Pojazd("WZ12345", "osobowy", 2023, 15230.0));
        flota.add(new Pojazd("KR99887", "dostawczy", 2014, 48120.5));
        flota.add(new Pojazd("WA00001", "motocykl", 1999, 2300.0));
        flota.add(new Pojazd("GD44321", "osobowy", 2019, 21050.0));
        flota.add(new Pojazd("PO11223", "dostawczy", 2024, 5500.0));
        flota.add(new Pojazd("LU99881", "motocykl", 2022, 25000.0));

        Collections.sort(flota, new Comparator<Pojazd>() {
            @Override
            public int compare(Pojazd o1, Pojazd o2) {
                return Integer.compare(o1.getRokProdukcji(), o2.getRokProdukcji());
            }
        });

        int obecnyRok = LocalDate.now().getYear();
        generujRaport(flota, obecnyRok);
    }

    /**
     * Generuje i wyświetla w konsoli raport pojazdów wymagających serwisu.
     * Wylicza wskaźnik procentowy floty z zaokrągleniem matematycznym.
     *
     * @param flota     Lista wszystkich pojazdów w firmie
     * @param obecnyRok Aktualny rok kalendarzowy przekazany do nagłówka
     */
    private static void generujRaport(ArrayList<Pojazd> flota, int obecnyRok) {
        System.out.println("=== RAPORT SERWISOWY — " + obecnyRok + " ===");

        int wymagajaceSerwisu = 0;

        for (Pojazd p : flota) {
            if (p.czyWymagaSerwisu()) {
                wymagajaceSerwisu++;
            }
        }

        int procent = (wymagajaceSerwisu * 100 + flota.size() / 2) / flota.size();

        System.out.println("Pojazdy wymagające serwisu (" + wymagajaceSerwisu + " z " + flota.size() + ", " + procent + "%):");

        for (Pojazd p : flota) {
            if (p.czyWymagaSerwisu()) {
                System.out.println(" " + p.toString());
            }
        }

        System.out.println("================================");
    }
}