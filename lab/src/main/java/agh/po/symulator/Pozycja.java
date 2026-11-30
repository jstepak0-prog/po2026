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



    public void przemiesc(double dt, double v, Pozycja cel) {
        double krok = v * dt;
        double dx = cel.x - this.x;
        double dy = cel.y - this.y;
        double odlOdCelu = Math.sqrt(dx*dx + dy*dy);

        if (krok >= odlOdCelu) {
            this.x = cel.x;
            this.y = cel.y;
        } else {
            this.x += krok * dx / odlOdCelu;
            this.y += krok * dy / odlOdCelu;
        }
    }

    public String getPozycja(){
        return x + "," + y;
    }

    public double getX() {
        return x;
    }

    public double getY() {
        return y;
    }

}
