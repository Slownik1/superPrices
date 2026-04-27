package org.example.superprices.scrapping;

import org.example.superprices.entity.Promo;
import org.example.superprices.service.PromoService;
import org.openqa.selenium.*;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.remote.RemoteWebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.springframework.stereotype.Component;

import java.net.MalformedURLException;
import java.net.URL;
import java.time.Duration;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

@Component
public class Scrapper {

    private final PromoService promoService;

    public Scrapper(PromoService promoService) {
        this.promoService = promoService;
    }

    public void scrappData(String startStation, String endStation, int numbersOfDayToCheck) {

        URL url = null;
        try {
            url = new URL("http://selenium:4444/wd/hub");
        } catch (MalformedURLException e) {
            throw new RuntimeException(e);
        }

        ChromeOptions options = new ChromeOptions();
        options.addArguments("--headless=new");
        options.addArguments("--no-sandbox");
        options.addArguments("--disable-dev-shm-usage");
        options.addArguments("--window-size=1920,1080");

        WebDriver driver = new RemoteWebDriver(url, options);

        try {
            driver.get("https://www.intercity.pl/pl/lowcypromo/");

            driver.findElement(By.id("CybotCookiebotDialogBodyButtonDecline")).click();

            ((JavascriptExecutor) driver).executeScript("document.body.style.zoom = '0.5'");

            driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(2));

            WebElement fromStationField =  driver.findElement(By.id("stname-0"));
            fromStationField.sendKeys(startStation);

            try {
                    Thread.sleep(1000);
                } catch (InterruptedException e) {
                    throw new RuntimeException(e);
                }

            fromStationField.sendKeys(Keys.ARROW_DOWN);
            fromStationField.sendKeys(Keys.ENTER);

            WebElement toStationField = driver.findElement(By.id("stname-1"));
            toStationField.sendKeys(endStation);

             try {
                    Thread.sleep(1000);
                } catch (InterruptedException e) {
                    throw new RuntimeException(e);
                }
            toStationField.sendKeys(Keys.ARROW_DOWN);
            toStationField.sendKeys(Keys.ENTER);

            LocalDate today = LocalDate.now();
            WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(2));

            for (int i = 0; i <= numbersOfDayToCheck; i++) {

                LocalDate dataToSearch = today.plusDays(i);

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

                WebElement searchButton = driver.findElement(By.xpath("//button[contains(text(), 'Wyszukaj')] | //div[contains(@class, 'button') and contains(text(), 'Wyszukaj')]"));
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
                            String[] end = endTime.split("\\s");

                            //TODO Add DTO
                            Promo promo = new Promo();
                            promo.setStartStation(startCity);
                            promo.setEndStation(endCity);
                            promo.setStartHour(start[0]);
                            promo.setStartDate(start[1]);
                            promo.setEndHour(end[0]);
                            promo.setEndDate(end[1]);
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
        } finally {
            driver.quit();
        }
    }
}
