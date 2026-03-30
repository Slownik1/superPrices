package org.example.superprices;

import org.example.superprices.Service.PromoService;
import org.example.superprices.Entity.Promo;
import org.openqa.selenium.*;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ConfigurableApplicationContext;

import java.time.Duration;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

@SpringBootApplication
public class SuperPricesApplication {

    public static void main(String[] args) {
        ConfigurableApplicationContext ctx = SpringApplication.run(SuperPricesApplication.class, args);

        PromoService promoService = ctx.getBean(PromoService.class);

        WebDriver driver = new ChromeDriver();
        driver.get("https://www.intercity.pl/pl/lowcypromo/");

        driver.findElement(By.id("CybotCookiebotDialogBodyButtonDecline")).click();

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

        for (int i = 0; i <= 5; i++) {

            LocalDate dataToSearch = today.plusDays(i);

            WebElement dateInput = wait.until(
                    ExpectedConditions.elementToBeClickable(By.id("date_picker"))
            );

            dateInput.clear();
            dateInput.sendKeys(dataToSearch.toString());

            WebElement searchButton = driver.findElement(By.xpath("/html/body/div[3]/div/header/div[2]/div/div/div/div[3]/div/button"));
            searchButton.click();

            try {
                wait.until(ExpectedConditions.presenceOfElementLocated(
                        By.id("parent-ic-search-results")
                ));
            }catch (Exception ex){
                System.out.println("NO DATA");
            }

            List<WebElement> findedOffer = driver.findElements(By.id("parent-ic-search-results"));

            for (WebElement offer : findedOffer) {

                List<WebElement> singlePromo = offer.findElements(By.className("itinerarySummary__destinations"));

                for (WebElement webElement : singlePromo) {

                    WebElement startStation = webElement.findElement(By.xpath(".//div[1]/div[1]"));
                    WebElement endStation = webElement.findElement(By.xpath(".//div[1]/div[3]"));

                    WebElement price = webElement.findElement(By.xpath(".//div[2]//strong"));

                    String startCity = startStation.findElement(By.className("city")).getText();
                    String startTime = startStation.findElement(By.className("time")).getText();

                    String endCity = endStation.findElement(By.className("city")).getText();
                    String endTime = endStation.findElement(By.className("time")).getText();

                    String result = startCity + " " + startTime + " - "
                            + endCity + " " + endTime
                            + " PRICE: " + price.getText();

                    System.out.println(result.replace("\n", " "));

                    resultList.add(result);

                    // Konwersja do encji Promo i zapis przez PromoService
                    try {
                        Promo promo = new Promo();
                        promo.setStartStation(startCity);
                        promo.setEndStation(endCity);
                        promo.setStartDate(dataToSearch);
                        promo.setEndDate(dataToSearch);
                        promo.setPrice(price.getText());

                        promoService.save(promo);
                    } catch (Exception e) {
                        System.out.println("Failed to save promo: " + e.getMessage());
                    }
                }
            }

        }

    }
}
