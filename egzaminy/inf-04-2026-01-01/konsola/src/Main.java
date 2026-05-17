import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        Kosc kosc = new Kosc();

        Scanner sc = new Scanner(System.in);
        System.out.println("Wprowadz ilosc oczek do kosci nr. 2: ");
        int iloscOczek = sc.nextInt();

        Kosc kosc1 = new Kosc(iloscOczek);

        System.out.println("Ilość utworzonych instancji: " + Kosc.iloscInstancji);

        System.out.println(kosc.liczbaOczek);
        System.out.println(kosc.wartosciKosci());
        System.out.println(kosc.obrazy[kosc.idObrazu]);

        System.out.println(kosc1.liczbaOczek);
        System.out.println(kosc1.wartosciKosci());
        System.out.println(kosc1.obrazy[kosc1.idObrazu]);
    }
}