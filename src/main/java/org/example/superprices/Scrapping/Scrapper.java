package org.example.superprices.Scrapping;

import org.example.superprices.Entity.Promo;
import org.example.superprices.Service.PromoService;
import org.openqa.selenium.*;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.springframework.stereotype.Component;

import java.time.Duration;
import java.time.LocalDate;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.concurrent.ThreadLocalRandom;

import static java.awt.SystemColor.window;

@Component
public class Scrapper {

    private final PromoService promoService;
    private final DateTimeFormatter formatter = DateTimeFormatter.ofPattern("HH:mm yyyy-MM-dd");
    private final DateTimeFormatter sqlFormatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");

    public Scrapper(PromoService promoService) {
        this.promoService = promoService;
    }

    public void scrappData() {
        WebDriver driver = new ChromeDriver();
        driver.get("https://www.intercity.pl/pl/lowcypromo/");

        driver.findElement(By.id("CybotCookiebotDialogBodyButtonDecline")).click();

        ((JavascriptExecutor) driver).executeScript("document.body.style.zoom = '0.5'");

        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(2));

        driver.findElement(By.id("stname-0")).sendKeys("Katowice (dowolna stacja)");

        List<WebElement> fromStationList = driver.findElements(By.xpath("/html/body/div[3]/div/header/div[2]/div/div/div/div[1]/div/form/div/div[1]/div/div/ul/li[1]/a"));
        fromStationList.get(0).click();

        driver.findElement(By.id("stname-1")).sendKeys("Wodzisław Śląski");
        List<WebElement> toStationList = driver.findElements(By.xpath("/html/body/div[3]/div/header/div[2]/div/div/div/div[1]/div/form/div/div[2]/div/ul/li[1]/a"));
        toStationList.get(0).click();

        LocalDate today = LocalDate.now();
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(2));

        List<String> resultList = new ArrayList<>();

        for (int i = 0; i <= 30; i++) {

            LocalDate dataToSearch = today.plusDays(i);
            System.out.println("Dzień szukania: " + dataToSearch);

            WebElement dateInput = wait.until(
                    ExpectedConditions.elementToBeClickable(By.id("date_picker"))
            );

            ((JavascriptExecutor) driver).executeScript(
                    "arguments[0].value = arguments[1];" +
                            "arguments[0].dispatchEvent(new Event('input', { bubbles: true }));" +
                            "arguments[0].dispatchEvent(new Event('change', { bubbles: true }));",
                    dateInput,
                    dataToSearch.toString()
            );

            WebElement searchButton = driver.findElement(By.xpath("/html/body/div[3]/div/header/div[2]/div/div/div/div[3]/div/button"));
            ((JavascriptExecutor) driver).executeScript("arguments[0].click();", searchButton);

            try {
                Thread.sleep(2000);
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }

            try {
                wait.until(ExpectedConditions.visibilityOfElementLocated(
                        By.id("parent-ic-search-results")
                ));
            } catch (Exception ex) {
                System.out.println("NO DATA");
            }

            List<WebElement> findedOffer = driver.findElements(By.id("parent-ic-search-results"));
            List<Promo> promosToSave = new ArrayList<>();

            for (WebElement offer : findedOffer) {
                List<WebElement> singlePromo = offer.findElements(By.className("itinerarySummary__destinations"));

                for (WebElement webElement : singlePromo) {
                    try {
                        String startCity = webElement.findElement(By.xpath(".//div[1]/div[1]//div[@class='city']")).getText();
                        String startTime = webElement.findElement(By.xpath(".//div[1]/div[1]//div[@class='time']")).getText();
                        String endCity = webElement.findElement(By.xpath(".//div[1]/div[3]//div[@class='city']")).getText();
                        String endTime = webElement.findElement(By.xpath(".//div[1]/div[3]//div[@class='time']")).getText();
                        String priceText = webElement.findElement(By.xpath(".//div[2]//strong")).getText();

                        String[] start = startTime.split("\\s");
                        System.out.println(Arrays.toString(start));

                        String[] end = endTime.split("\\s");

                        //TODO Add DTO
                        Promo promo = new Promo();
                        promo.setStartStation(startCity);
                        promo.setEndStation(endCity);
                        promo.setStartHour(LocalTime.parse(start[0]));
                        promo.setStartDate(LocalDate.parse(start[1]));
                        promo.setEndHour(LocalTime.parse(end[0]));
                        promo.setEndDate(LocalDate.parse(end[1]));
                        promo.setPrice(priceText);

                        promosToSave.add(promo);

                    } catch (StaleElementReferenceException e) {
                        System.out.println("Element odświeżył się w trakcie czytania, pomijam rekord.");
                    }
                }
            }

            for (Promo p : promosToSave) {
                promoService.save(p);
            }

        }

    }
}
