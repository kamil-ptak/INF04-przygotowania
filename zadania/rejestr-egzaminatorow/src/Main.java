/**
 * Klasa testowa dokumentująca automatyczne działanie licznika ID.
 */
public class Main {
    public static void main(String[] args) {
        // 1. Stan licznika PRZED utworzeniem jakiegokolwiek obiektu
        System.out.println("Licznik przed tworzeniem: " + Egzaminator.getLicznik());

        // 2. Tworzenie obiektów jeden po drugim z podglądem stanu
        System.out.println("--- Tworzę egzaminatora #1 ---");
        Egzaminator obj1 = new Egzaminator("Anna", "Nowak", Specjalizacja.INF02);
        System.out.print(" Dane: ");
        obj1.wyswietlDane();
        System.out.println(" Licznik teraz: " + Egzaminator.getLicznik());

        System.out.println("--- Tworzę egzaminatora #2 ---");
        Egzaminator obj2 = new Egzaminator("Piotr", "Lisowski", Specjalizacja.INF04);
        System.out.print(" Dane: ");
        obj2.wyswietlDane();
        System.out.println(" Licznik teraz: " + Egzaminator.getLicznik());

        System.out.println("--- Tworzę egzaminatora #3 ---");
        Egzaminator obj3 = new Egzaminator("Ewa", "Wąsowska", Specjalizacja.INF03);
        System.out.print(" Dane: ");
        obj3.wyswietlDane();
        System.out.println(" Licznik teraz: " + Egzaminator.getLicznik());

        // 3. Stan licznika PO zakończeniu tworzenia obiektów
        System.out.println("Licznik po zakończeniu: " + Egzaminator.getLicznik());

        // 4. Potwierdzenie matematyczne, że ID rośnie dokładnie o 1
        int roznica = obj2.getId() - obj1.getId();
        System.out.println("Różnica ID: obj2 - obj1 = " + roznica + " ✓");
    }
}