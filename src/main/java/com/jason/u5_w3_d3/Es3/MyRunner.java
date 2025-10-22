package com.jason.u5_w3_d3.Es3;

import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

@Component
public class MyRunner implements CommandLineRunner {
    @Override
    public void run(String... args) {

        Tenente tenente = new Tenente();
        Capitano capitano = new Capitano();
        Maggiore maggiore = new Maggiore();
        Colonnello colonnello = new Colonnello();
        Generale generale = new Generale();

        tenente.setNext(capitano);
        capitano.setNext(maggiore);
        maggiore.setNext(colonnello);
        colonnello.setNext(generale);


        int[] importi = {500, 1000, 1500, 2500, 3500, 4500, 5500};

        System.out.println("-Chain of Responsibility-");
        for (int imp : importi) {
            Ufficiale resp = tenente.handle(imp);
            if (resp != null) {
                System.out.println("Importo: " + imp + " -> " + resp.getRuolo() + " (stipendio=" + resp.getStipendio() + ") - funzione: " + resp.funzione());
            } else {
                System.out.println("Importo: " + imp + " -> Nessun ufficiale percepisce almeno " + imp);
            }
        }
    }
}
