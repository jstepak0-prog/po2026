package agh.po.symulator;

public class SkrzyniaBiegow extends Komponent{
    private int aktualnyBieg;
    private int iloscBiegow;
    private Sprzeglo sprzeglo;

    public SkrzyniaBiegow() {
        super();
        this.iloscBiegow = 5;
        this.aktualnyBieg = 0;
        this.sprzeglo = new Sprzeglo();
    }

    public SkrzyniaBiegow(String producent, String model, int iloscBiegow, Sprzeglo sprzeglo) {
        super(producent, model);
        this.iloscBiegow = iloscBiegow;
        this.aktualnyBieg = 0;
        this.sprzeglo = sprzeglo;
    }


    public void zwiekszBieg() {
        if (sprzeglo.jakiStanSprzegla()) {
            if (aktualnyBieg < iloscBiegow) {
                aktualnyBieg++;
            }
        }
    }

    public void zmniejszBieg(){
        if (sprzeglo.jakiStanSprzegla()) {
            if (aktualnyBieg > 0) {
                aktualnyBieg--;
            }
        }
    }

    public void zerujBieg() {
        this.aktualnyBieg = 0;
    }

    public int getAktualnyBieg() {
        return aktualnyBieg;
    }

    public int getIloscBiegow() {
        return iloscBiegow;
    }

    public Sprzeglo getSprzeglo() {
        return sprzeglo;
    }
}
