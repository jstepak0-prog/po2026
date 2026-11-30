package agh.po.symulator;

public class Silnik extends Komponent{
    private int maxObroty;
    private int obroty;

    public Silnik() {
        super();
        this.maxObroty = 5000;
        this.obroty = 0;
    }

    public Silnik(String producent, String model, int maxObroty) {
        super(producent, model);
        this.maxObroty = maxObroty;
        this.obroty = 0;
    }

    public void uruchom(){
        this.obroty = 800;
        System.out.println("silnik uruchomiony.");
        System.out.println("obroty = " + obroty);
    }

    public void zatrzymaj(){
        this.obroty = 0;
        System.out.println("silnik zatrzymany.");
        System.out.println("obroty = " + obroty);
    }

    public void zwiekszObroty() {
        obroty = obroty + 100;
        if (obroty > maxObroty) {
            obroty = maxObroty;
        }
        System.out.println("obroty = " + obroty);
    }

    public void zmniejszObroty() {
        obroty = obroty - 100;
        if (obroty < 800) {
            obroty = 800;
        }
        System.out.println("obroty = " + obroty);
    }

    public int getObroty() {
        return obroty;
    }

    public int getMaxObroty() {
        return maxObroty;
    }

}
