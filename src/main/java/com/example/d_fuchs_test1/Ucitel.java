package com.example.d_fuchs_test1;

public class Ucitel {

    private String jmeno;
    private String vyucujici_predmet;
    private int hodnoceni;

    public Ucitel(String jmeno, String vyucujici_predmet, int hodnoceni) {
        this.jmeno = jmeno;
        this.vyucujici_predmet = vyucujici_predmet;
        this.hodnoceni = hodnoceni;
    }

    public String getJmeno() {
        return jmeno;
    }

    public String getVyucujici_predmet() {
        return vyucujici_predmet;
    }

    public int getHodnoceni() {
        return hodnoceni;
    }

    @Override
    public String toString() {
        return jmeno;
    }
}
