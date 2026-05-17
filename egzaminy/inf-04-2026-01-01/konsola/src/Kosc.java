import java.util.Random;

public class Kosc {
    Random random = new Random();
    public static int iloscInstancji = 0;
    public String[] obrazy = {"kosc0.png", "kosc1.png", "kosc2.png", "kosc3.png", "kosc4.png", "kosc5.png", "kosc6.png"};
    public int liczbaOczek;
    public int idObrazu;
    boolean czyDostepna;

    public Kosc(int liczbaOczek) {
        if(liczbaOczek < 1 || liczbaOczek > 6){
            liczbaOczek = 0;
        }

        this.liczbaOczek = liczbaOczek;
        this.idObrazu = liczbaOczek;
        this.czyDostepna = true;

        iloscInstancji++;
    }

    public Kosc() {
        int liczbaOczek = random.nextInt(1, 6) + 1;

        this.liczbaOczek = liczbaOczek;
        this.idObrazu = liczbaOczek;
        this.czyDostepna = true;

        iloscInstancji++;
    }

    public void rzutKoscia(){
        int liczbaOczek = random.nextInt(1, 6) + 1;

        this.liczbaOczek = liczbaOczek;
        this.idObrazu = liczbaOczek;
    }

    public void zablokujKosc(){
        this.czyDostepna = false;
    }

    public String wartosciKosci(){
        switch (liczbaOczek){
            case 0:
                return "zero";
            case 1:
                return "jeden";
            case 2:
                return "dwa";
            case 3:
                return "trzy";
            case 4:
                return "cztery";
            case 5:
                return "pięć";
            case 6:
                return "sześć";
            default:
                throw new IllegalStateException("Unexpected value: " + liczbaOczek);
        }
    }
}
