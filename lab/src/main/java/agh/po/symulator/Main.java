package agh.po.symulator;

public class Main {
    public static void main(String[] args) {

        Sprzeglo sprzeglo = new Sprzeglo("Sachs", "Sport");
        SkrzyniaBiegow skrzynia = new SkrzyniaBiegow("ZF", "6HP", 6, sprzeglo);
        Silnik silnik = new Silnik("Honda", "VTEC", 7500);
        Pozycja pozycja = new Pozycja(0, 0);

        Samochod mojSamochod = new Samochod(silnik, skrzynia, pozycja);

        Samochod innySamochod = new Samochod();

        mojSamochod.wyswietlStan();
        mojSamochod.wlacz();
        mojSamochod.wyswietlStan();

        mojSamochod.getSkrzynia().getSprzeglo().wcisnij();
        mojSamochod.getSkrzynia().zwiekszBieg();
        mojSamochod.wyswietlStan();

        mojSamochod.getSkrzynia().zwiekszBieg();
        mojSamochod.getSkrzynia().getSprzeglo().zwolnij();

        mojSamochod.getPozycja().aktualizujPozycje(10, 90);
        mojSamochod.wyswietlStan();


        innySamochod.wyswietlStan();


        Pozycja cel2 = new Pozycja(30, 40);
        double dt = 0.1;
        double v = 100;





    }
}
