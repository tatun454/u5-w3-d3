package com.jason.u5_w3_d3.Es1;

import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import java.util.Calendar;

@Component
public class MyRunner implements CommandLineRunner {
    @Override
    public void run(String... args) throws Exception {
        Info info = new Info();
        info.setNome("Mario");
        info.setCognome("Rossi");
        Calendar cal = Calendar.getInstance();
        cal.set(1990, Calendar.JANUARY, 15);
        info.setDataDiNascita(cal.getTime());

        DataSource adapter = new InfoAdapter(info);
        UserData user = new UserData();
        user.getData(adapter);

        System.out.println("-Adapter-");
        System.out.println(user);
    }
}
