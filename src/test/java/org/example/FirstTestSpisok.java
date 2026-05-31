package org.example;

import org.example.pages.FirstPage;
import org.junit.After;
import org.junit.Assert;
import org.junit.Before;
import org.junit.Test;
import org.junit.runner.RunWith;
import org.junit.runners.Parameterized;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.Arrays;
import java.util.Collection;

@RunWith(Parameterized.class)
public class FirstTestSpisok {
    private WebDriver driver;
    private static final FirstPage elements = new FirstPage();

    private final By questionLocator;
    private final By answerLocator;
    private final String expectedText;


    public FirstTestSpisok(By questionLocator, By answerLocator, String expectedText) {
        this.questionLocator = questionLocator;
        this.answerLocator = answerLocator;
        this.expectedText = expectedText;
    }


    @Parameterized.Parameters
    public static Collection<Object[]> getTestData() {
        return Arrays.asList(new Object[][] {
                {elements.vagVoprosPriceMost,elements.otvetPriceMost, "Сутки — 400 рублей. Оплата курьеру — наличными или картой."},
                {elements.vagVoprosHowManySamoc,elements.otvetHowManySamoc, "Пока что у нас так: один заказ — один самокат. Если хотите покататься с друзьями, можете просто сделать несколько заказов — один за другим."},
                {elements.vagVoprosTimeRent,elements.otvetTimeRent, "Допустим, вы оформляете заказ на 10 мая. Расчёт времени начнётся с момента, когда вы оплатите заказ курьеру. Если мы привезли самокат 10 мая в 20:30, суточная аренда закончится 11 мая в 20:30."},
                {elements.vagVoprosSamocToday,elements.otvetSamocToday, "Только если вы оформили заказ до 20:00. Если после — курьер привезёт самокат на следующий день."},
                {elements.vagVoprosReturnSamoc,elements.otvetReturnSamoc, "Пока что нет! Но если что-то пошло не так, вы можете самокат вернуть, а мы подберём другой период. Штрафа не будет — все мы люди."},
                {elements.vagVoprosGerPower,elements.otvetGerPower, "Самокат приезжает к вам с полной зарядкой. Этого хватает на восемь часов — даже если будете кататься без перерывов. Зарядка не понадобится."},
                {elements.vagVoprosCansel,elements.otvetCansel, "Да, пока самокат не заблокирован курьером — отменить можно. Но если курьер уже в пути, отмена платная."},
                {elements.vagVoprosFarFarAway,elements.otvetFarFarAway, "Да, обязательно. Всем за МКАД самокаты везёт курьер на машине. Штрафа нет, но за доставку нужно будет доплатить 400 рублей."}
        });
    }

    @Before
    public void setUp() {
        driver = new ChromeDriver();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(3));
        driver.get("https://qa-scooter.praktikum-services.ru/");
    }


    @Test
    public void checkAccordionQuestions() throws Exception {
        // Скролл
        ((org.openqa.selenium.JavascriptExecutor) driver)
                .executeScript("window.scrollTo(0, document.body.scrollHeight);");

        Thread.sleep(300); // Даем долю секунды на завершение прокрутки


        driver.findElement(questionLocator).click();

        // Ждем ответ и берем текст
        WebElement answerElement = new WebDriverWait(driver, Duration.ofSeconds(5))
                .until(ExpectedConditions.visibilityOfElementLocated(answerLocator));

        String actualText = answerElement.getText();
        Assert.assertEquals("Текст ответа не совпадает!", expectedText, actualText);
    }

    @After
    public void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }
}