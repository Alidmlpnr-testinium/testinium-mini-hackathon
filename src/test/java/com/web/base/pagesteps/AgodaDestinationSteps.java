package com.web.base.pagesteps;

import com.thoughtworks.gauge.Step;
import com.web.base.pages.AgodaHomePage;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;


public class AgodaDestinationSteps extends BaseSteps {
    @Step("Antalya destinasyonunu seç")
    public void selectAntalyaAndSearch() {
        // 1) Sayfayı aç
        WebDriver driver = new ChromeDriver();
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));
        driver.get("https://www.agoda.com/tr-tr/?ds=d0pXSmUSQqqz5Nju");

        // 2) Arama kutusunu bul ve tıkla
        WebElement searchBox = driver.findElement(By.id("textInput"));
        searchBox.click();

        // 3) Antalya yaz
        searchBox.sendKeys("Antalya");

        // 4) Dropdown’dan Antalya’yı seç (contains ile güvenli)

        WebElement antalyaOption = wait.until(
                ExpectedConditions.elementToBeClickable(
                        By.xpath("//li[@data-text='Antalya']")
                )
        );
        antalyaOption.click();

        By nextMonthBtn = By.xpath("//button[@data-selenium='calendar-next-month-button']");

        for (int i = 0; i < 7; i++) {
            WebElement btn = wait.until(ExpectedConditions.visibilityOfElementLocated(nextMonthBtn));

            ((JavascriptExecutor) driver).executeScript("arguments[0].click();", btn);

            try {
                Thread.sleep(300);
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
        }



        // 1 Temmuz ve 6 Temmuz için tarih stringleri
        String checkIn = "2026-07-01";
        String checkOut = "2026-07-06";

        // Check-in için locator
        String checkInXpath = "//span[@data-selenium-date='" + checkIn + "']";
        // Check-out için locator
        String checkOutXpath = "//span[@data-selenium-date='" + checkOut + "']";

        // Takvim açıldıktan sonra 1 Temmuz'u bekleyip tıkla
        WebElement checkInElem = wait.until(
                ExpectedConditions.elementToBeClickable(
                        By.xpath(checkInXpath)
                )
        );
        checkInElem.click();

        // Sonra 6 Temmuz'u bekleyip tıkla
        WebElement checkOutElem = wait.until(
                ExpectedConditions.elementToBeClickable(
                        By.xpath(checkOutXpath)
                )
        );
        checkOutElem.click();

    }




}