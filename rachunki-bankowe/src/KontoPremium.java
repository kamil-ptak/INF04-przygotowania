public class KontoPremium extends Konto {
    private double limitDebetu;

    public KontoPremium(int numerKonta, double saldo) {
        super(numerKonta, saldo);
    }

    @Override
    public void wyplata(double kwotaDoWyplacenia){
        if(kwotaDoWyplacenia > 0 && (getSaldo() - kwotaDoWyplacenia >= -kwotaDoWyplacenia)){
            setSaldo(getSaldo() - kwotaDoWyplacenia);
            System.out.println("Wypłacono z konta: " + kwotaDoWyplacenia);
        }
        System.out.println("Kwota do wypłacenia jest niepoprawna");
    }

    @Override
    public void wplata(double kwotaDoWplacenia){
        if(kwotaDoWplacenia > 0){
            setSaldo((getSaldo() + kwotaDoWplacenia) * 1.001);
            System.out.println("Wpłacono do konta: " + kwotaDoWplacenia);
        }
        System.out.println("Kwota do wpłacenia jest niepoprawna");
    }

}
