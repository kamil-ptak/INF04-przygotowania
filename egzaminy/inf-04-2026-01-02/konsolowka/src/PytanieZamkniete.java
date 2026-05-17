public class PytanieZamkniete extends Pytanie {
    private String odpowiedzA;
    private String odpowiedzB;
    private String odpowiedzC;
    private char poprawnaOdpowiedz;

    public PytanieZamkniete(String trescPytania, String nazwaPlikuZdjecia,
                            String odpowiedzA, String odpowiedzB, String odpowiedzC,
                            char poprawnaOdpowiedz) {
        super(trescPytania, nazwaPlikuZdjecia);
        this.odpowiedzA = odpowiedzA;
        this.odpowiedzB = odpowiedzB;
        this.odpowiedzC = odpowiedzC;
        this.poprawnaOdpowiedz = poprawnaOdpowiedz;
    }

    @Override
    public boolean sprawdzOdpowiedz(char odpowiedzUzytkownika) {
        if (odpowiedzUzytkownika == this.poprawnaOdpowiedz) {
            this.czyPoprawna = true;
        } else {
            this.czyPoprawna = false;
        }
        return this.czyPoprawna;
    }
}