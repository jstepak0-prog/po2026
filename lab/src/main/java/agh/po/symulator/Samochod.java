package agh.po.symulator;

public class Samochod {
    private Silnik silnik;
    private SkrzyniaBiegow skrzynia;
    private Pozycja pozycja;

    public Samochod() {
        this.silnik = new Silnik();
        this.skrzynia = new SkrzyniaBiegow();
        this.pozycja = new Pozycja();
    }

    public Samochod(Silnik silnik, SkrzyniaBiegow skrzynia, Pozycja pozycja) {
        this.silnik = silnik;
        this.skrzynia = skrzynia;
        this.pozycja = pozycja;
    }

    public void wlacz(){
        silnik.uruchom();
    }

    public void wylacz(){
        silnik.zatrzymaj();
        skrzynia.zerujBieg();
    }

    public Silnik getSilnik() {
        return silnik;
    }

    public SkrzyniaBiegow getSkrzynia() {
        return skrzynia;
    }

    public Pozycja getPozycja() {
        return pozycja;
    }

    public void wyswietlStan() {
        System.out.println("---------------------------");
        System.out.println("Obroty silnika: " + silnik.getObroty() + " / " + silnik.getMaxObroty());
        System.out.println("Aktualny bieg: " + skrzynia.getAktualnyBieg() + " / " + skrzynia.getIloscBiegow());
        System.out.println("Sprzeglo wcisniete: " + skrzynia.getSprzeglo().jakiStanSprzegla());
        System.out.println("Aktualna pozycja: " + pozycja.getPozycja());
        System.out.println("---------------------------");
    }
}
