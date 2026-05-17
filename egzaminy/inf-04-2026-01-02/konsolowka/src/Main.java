import java.util.Scanner;

/**
 * Klasa główna odpowiedzialna za przeprowadzenie testów działania klas quizu.
 */
public class Main {
    /**
     * Metoda uruchomieniowa programu.
     * * @param args Argumenty linii poleceń
     */
    public static void main(String[] args) {
        // Pytanie pytanieAbstrakcyjne = new Pytanie("Treść", "foto.png");

        Scanner scanner = new Scanner(System.in);

        System.out.print("Wpisz treść pytania: ");
        String tresc = scanner.nextLine();

        System.out.print("Wpisz nazwę pliku graficznego: ");
        String plik = scanner.nextLine();

        System.out.print("Wpisz treść odpowiedzi A: ");
        String odpA = scanner.nextLine();

        System.out.print("Wpisz treść odpowiedzi B: ");
        String odpB = scanner.nextLine();

        System.out.print("Wpisz treść odpowiedzi C: ");
        String odpC = scanner.nextLine();

        System.out.print("Wpisz literę poprawnej odpowiedzi (A, B lub C): ");
        char poprawna = scanner.nextLine().toUpperCase().charAt(0);

        PytanieZamkniete pytanie = new PytanieZamkniete(tresc, plik, odpA, odpB, odpC, poprawna);

        System.out.println("\n--- URUCHOMIENIE QUIZU ---");
        System.out.println("Pytanie: " + tresc);
        System.out.println("A: " + odpA);
        System.out.println("B: " + odpB);
        System.out.println("C: " + odpC);

        System.out.print("Twoja odpowiedź (A/B/C): ");
        char odpowiedzUzytkownika = scanner.nextLine().toUpperCase().charAt(0);

        if (pytanie.sprawdzOdpowiedz(odpowiedzUzytkownika)) {
            System.out.println("Odpowiedź prawidłowa");
        } else {
            System.out.println("Odpowiedź nieprawidłowa");
        }
    }
}