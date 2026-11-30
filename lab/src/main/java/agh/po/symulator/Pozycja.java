package agh.po.symulator;

public class Pozycja {
    private double x;
    private double y;

    public Pozycja(){
        this.x = 0.0;
        this.y = 0.0;
    }

    public Pozycja(double x, double y){
        this.x = x;
        this.y = y;
    }

    public void aktualizujPozycje(double dodajX, double dodajY){
        this.x += dodajX;
        this.y += dodajY;
    }

    public String getPozycja(){
        return x + "," + y;
    }

}
