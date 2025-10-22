package com.jason.u5_w3_d3.Es3;

public abstract class Ufficiale {
    protected int stipendio;
    protected String ruolo;
    protected Ufficiale next;

    public Ufficiale(int stipendio, String ruolo) {
        this.stipendio = stipendio;
        this.ruolo = ruolo;
    }

    public Ufficiale setNext(Ufficiale next) {
        this.next = next;
        return next;
    }


    public Ufficiale handle(int importo) {
        if (this.stipendio >= importo) {
            return this;
        }
        if (next != null) {
            return next.handle(importo);
        }
        return null;
    }

    public String getRuolo() { return ruolo; }
    public int getStipendio() { return stipendio; }


    public abstract String funzione();
}
