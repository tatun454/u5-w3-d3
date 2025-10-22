package com.jason.u5_w3_d3.Es3;

public class Capitano extends Ufficiale {
    public Capitano() { super(2000, "Capitano"); }

    @Override
    public String funzione() {
        return "Supervisiona le operazioni tattiche";
    }
}
