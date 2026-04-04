package org.example.superprices;

import org.example.superprices.Scrapping.Scrapper;
import org.example.superprices.Service.PromoService;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ConfigurableApplicationContext;
import org.springframework.scheduling.annotation.EnableScheduling;
import org.springframework.scheduling.annotation.Scheduled;


@SpringBootApplication
@EnableScheduling
public class SuperPricesApplication {

    public static void main(String[] args) {
        ConfigurableApplicationContext ctx = SpringApplication.run(SuperPricesApplication.class, args);

//        Scrapper scrapper = ctx.getBean(Scrapper.class);
//
//        scrapper.scrappData("Katowice (dowolna stacja)", "Wodzisław Śląski", 45);
//        scrapper.scrappData("Wodzisław Śląski", "Katowice (dowolna stacja)", 45);

        PromoService promoService = ctx.getBean(PromoService.class);

        promoService.bestPromos();



    }
}
