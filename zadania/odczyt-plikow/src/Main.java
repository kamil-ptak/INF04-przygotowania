import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;

/**
 * Klasa główna odpowiedzialna za przetwarzanie produktów i wyświetlanie etykiet.
 */
public class Main {

    /**
     * Metoda główna uruchamiająca import oraz prezentująca wygenerowane etykiety magazynowe.
     *
     * @param args Argumenty linii poleceń
     */
    public static void main(String[] args) {
        ArrayList<Produkt> wszystkieProdukty = new ArrayList<>();
        ArrayList<Produkt> poprawneKody = new ArrayList<>();
        ArrayList<String> bledneKodyNazwy = new ArrayList<>();

        try (BufferedReader reader = new BufferedReader(new FileReader("produkty.txt"))) {
            String linia;

            while ((linia = reader.readLine()) != null) {
                String[] czesci = linia.split(";");
                String nazwa = czesci[0];
                String cenaTekst = czesci[1];
                String iloscTekst = czesci[2];
                String kodPartii = czesci[3];

                if (cenaTekst.equalsIgnoreCase("BRAK")) {
                    System.out.println("[POMINIĘTO] " + nazwa + " — błędna cena: \"BRAK\"");
                    continue;
                }

                double cena = Double.parseDouble(cenaTekst);
                int ilosc = Integer.parseInt(iloscTekst);

                Produkt produkt = new Produkt(nazwa, cena, ilosc, kodPartii);
                wszystkieProdukty.add(produkt);

                if (produkt.czyKodPoprawny()) {
                    poprawneKody.add(produkt);
                } else {
                    bledneKodyNazwy.add(produkt.getNazwa());
                }
            }
        } catch (IOException e) {
            System.out.println("Problemy z plikiem: " + e.getMessage());
            return;
        }

        System.out.println("Wczytano " + wszystkieProdukty.size() + " produktów.");

        System.out.println("Produkty z POPRAWNYM kodem (" + poprawneKody.size() + "):");
        for (Produkt p : poprawneKody) {
            String sformatowanaCena = String.format("%.2f", p.getCena()).replace('.', ',');
            System.out.println(" " + p.getNazwa() + " | " + sformatowanaCena + " zł | " + p.getIlosc() + " szt | kod: " + p.getKodPartii());
        }

        System.out.println("Produkty z BŁĘDNYM kodem (" + bledneKodyNazwy.size() + "):");
        System.out.println(" " + String.join(", ", bledneKodyNazwy));

        System.out.println("\n=== SKRÓCONE ETYKIETY MAGAZYNOWE (TYLKO POPRAWNE KODY) ===");
        for (Produkt p : poprawneKody) {
            System.out.println(" " + p.getNazwa() + " → [" + p.generujEtykiete() + "]");
        }
    }
}