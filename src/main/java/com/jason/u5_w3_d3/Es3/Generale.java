package com.jason.u5_w3_d3.Es3;

public class Generale extends Ufficiale {
    public Generale() { super(5000, "Generale"); }
    @Override
    public String funzione() {
        return "Gestisce tutte le operazioni e i suoi sotto-ufficiali";
    }
}

