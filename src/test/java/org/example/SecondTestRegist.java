package org.example;

import org.example.pages.SecondPages;
import org.junit.After;
import org.junit.Assert;
import org.junit.Before;
import org.junit.Test;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class SecondTestRegist {
    private WebDriver driver = new ChromeDriver();
    private final SecondPages elements = new SecondPages();

    @Before
    public void setUp() {
        driver.get("https://qa-scooter.praktikum-services.ru/order");
    }

    @Test
    public void orderTest() {

        //Заполнение анкеты
        driver.findElement(elements.firstName).sendKeys("Саня");
        driver.findElement(elements.lastName).sendKeys("Саратов");
        driver.findElement(elements.address).sendKeys("Москва");

        driver.findElement(elements.metro).click();
        driver.findElement(elements.metro).sendKeys(Keys.DOWN, Keys.ENTER);
        driver.findElement(elements.foneNumber).sendKeys("12312323123");
        driver.findElement(elements.foneNumber).sendKeys(Keys.ENTER);

        //Ждем и нажимаем на кнопку
        new WebDriverWait(driver, Duration.ofSeconds(10))
                .until(ExpectedConditions.elementToBeClickable(elements.dalee)).click();

        //Ожидаем страницу заполнения аренды
        new WebDriverWait(driver, Duration.ofSeconds(10))
                .until(ExpectedConditions.visibilityOfElementLocated(elements.proRent));

        //Заполнение аренды

        //Выбор дня
        driver.findElement(elements.dateRent).sendKeys("25.12.2026");
        driver.findElement(elements.dateRent).sendKeys(Keys.ENTER);

        driver.findElement(elements.proRent).click();

        //Выбор срока аренды
        driver.findElement(elements.termDropTime).click();

        new WebDriverWait(driver, Duration.ofSeconds(5))
                .until(ExpectedConditions.elementToBeClickable(elements.timeRentSumcat)).click();

        //нажимаем на кнопку заказать
        driver.findElement(elements.finalOrderButton).click();

        //подтверждение заказа
        new WebDriverWait(driver, Duration.ofSeconds(15))
                .until(ExpectedConditions.elementToBeClickable(elements.redyRent)).click();

        //ожидание
        new WebDriverWait(driver, Duration.ofSeconds(3))
                .until(ExpectedConditions.visibilityOfElementLocated(elements.redyRent));

        //Проверка
        String successText = driver.findElement(elements.redyRent).getText();

        Assert.assertTrue("Окно успешного заказа не появилось!", successText.contains("Заказ оформлен"));
    }

    @After
    public void tearDown() {
        if (driver != null) {
            driver.quit();
            }
        }
}