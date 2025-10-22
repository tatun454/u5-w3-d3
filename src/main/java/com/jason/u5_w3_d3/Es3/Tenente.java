package com.jason.u5_w3_d3.Es3;

public class Tenente extends Ufficiale {
    public Tenente() { super(1000, "Tenente"); }

    @Override
    public String funzione() {
        return "Coordina la pattuglia";
    }
}
