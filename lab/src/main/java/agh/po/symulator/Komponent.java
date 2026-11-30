package agh.po.symulator;

public class Komponent {
    private String producent;
    private String model;


    public Komponent(){
        this.producent = "nieznany producent";
        this.model = "nieznany model";
    }
    public Komponent(String producent, String model){
        this.producent = producent;
        this.model = model;
    }

    public String getModel() {
        return model;
    }

    public String getProducent() {
        return producent;
    }


}
