package org.example.superprices.controller;

import com.mailjet.client.errors.MailjetException;
import org.example.superprices.email.EmailSender;
import org.example.superprices.scrapping.Scrapper;
import org.example.superprices.service.PromoService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class PromoController {

    private final PromoService promoService;
    private final Scrapper scrapper;
    private final EmailSender emailSender;

    public PromoController(PromoService promoService, Scrapper scrapper, EmailSender emailSender) {
        this.promoService = promoService;
        this.scrapper = scrapper;
        this.emailSender = emailSender;
    }

    @GetMapping("/superPromo")
    @ResponseBody
    public String scrapPromos() {


        scrapper.scrappData("Katowice (dowolna stacja)", "Wodzisław Śląski", 3);
        scrapper.scrappData("Wodzisław Śląski", "Katowice (dowolna stacja)", 3);


        try {
            emailSender.sendSimpleMessage(promoService.bestPromos());
        } catch (MailjetException e) {
            throw new RuntimeException(e);
        }

        return "OK";
    }

}
