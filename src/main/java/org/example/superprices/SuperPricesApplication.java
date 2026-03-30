package org.example.superprices;

import org.example.superprices.Scrapping.Scrapper;
import org.example.superprices.Service.PromoService;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ConfigurableApplicationContext;


@SpringBootApplication
public class SuperPricesApplication {

    public static void main(String[] args) {
        ConfigurableApplicationContext ctx = SpringApplication.run(SuperPricesApplication.class, args);

        Scrapper scrapper = ctx.getBean(Scrapper.class);

        scrapper.scrappData();

    }
}
