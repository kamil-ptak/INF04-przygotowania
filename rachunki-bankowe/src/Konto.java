public class Konto {
    private int numerKonta;
    private double saldo;

    public Konto(int numerKonta, double saldo) {
        this.numerKonta = numerKonta;
        this.saldo = saldo;
    }


    public int getNumerKonta() {
        return numerKonta;
    }

    public void setNumerKonta(int numerKonta) {
        this.numerKonta = numerKonta;
    }

    public double getSaldo() {
        return saldo;
    }

    public void setSaldo(double saldo) {
        this.saldo = saldo;
    }

    public void wyplata(double kwotaDoWyplacenia){
        if(saldo < 0){
            saldo = saldo - kwotaDoWyplacenia;
            System.out.println("Wypłacono z konta: " + kwotaDoWyplacenia);
        }
        System.out.println("Kwota do wypłacenia jest niepoprawna");
    }

    public void wplata(double kwotaDoWplacenia){
        if(kwotaDoWplacenia > 0){
            saldo = saldo + kwotaDoWplacenia;
            System.out.println("Wpłacono do konta: " + kwotaDoWplacenia);
        }
        System.out.println("Kwota do wpłacenia jest niepoprawna");
    }
}
