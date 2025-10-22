package com.jason.u5_w3_d3.Es1;

import java.time.Instant;
import java.time.LocalDate;
import java.time.Period;
import java.time.ZoneId;
import java.util.Date;

public class InfoAdapter implements DataSource {
    private final Info info;

    public InfoAdapter(Info info) {
        this.info = info;
    }

    @Override
    public String getNomeCompleto() {
        String n = info.getNome() != null ? info.getNome() : "";
        String c = info.getCognome() != null ? info.getCognome() : "";
        return (n + " " + c).trim();
    }

    @Override
    public int getEta() {

        Date d = info.getDataDiNascita();
        if (d == null) return 0;
        LocalDate birth = Instant.ofEpochMilli(d.getTime()).atZone(ZoneId.systemDefault()).toLocalDate();
        int years = Period.between(birth, LocalDate.now()).getYears();
        return Math.max(years, 0);
    }
}
