package org.example;

import org.example.pages.FirstPage;
import org.junit.After;
import org.junit.Assert;
import org.junit.Before;
import org.junit.Test;
import org.junit.runner.RunWith;
import org.junit.runners.Parameterized;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import java.time.Duration;
import java.util.Arrays;
import java.util.Collection;

@RunWith(Parameterized.class)
public class FirstTestSpisok {
    private WebDriver driver;
    private FirstPage firstPage;

    private final int index;
    private final String expectedText;

    public FirstTestSpisok(int index, String expectedText) {
        this.index = index;
        this.expectedText = expectedText;
    }

    @Parameterized.Parameters
    public static Collection<Object[]> getTestData() {
        return Arrays.asList(new Object[][] {
                {0, "Сутки — 400 рублей. Оплата курьеру — наличными или картой."},
                {1, "Пока что у нас так: один заказ — один самокат. Если хотите покататься с друзьями, можете просто сделать несколько заказов — один за другим."},
                {2, "Допустим, вы оформляете заказ на 10 мая. Расчёт времени начнётся с момента, когда вы оплатите заказ курьеру. Если мы привезли самокат 10 мая в 20:30, суточная аренда закончится 11 мая в 20:30."},
                {3, "Только если вы оформили заказ до 20:00. Если после — курьер привезёт самокат на следующий день."},
                {4, "Пока что нет! Но если что-то пошло не так, вы можете самокат вернуть, а мы подберём другой период. Штрафа не будет — все мы люди."},
                {5, "Самокат приезжает к вам с полной зарядкой. Этого хватает на восемь часов — даже если будете кататься без перерывов. Зарядка не понадобится."},
                {6, "Да, пока самокат не заблокирован курьером — отменить можно. Но если курьер уже в пути, отмена платная."},
                {7, "Да, обязательно. Всем за МКАД самокаты везёт курьер на машине. Штрафа нет, но за доставку нужно будет доплатить 400 рублей."}
        });
    }

    @Before
    public void setUp() {
        driver = new ChromeDriver();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
        driver.get("https://qa-scooter.praktikum-services.ru");

        // Инициализируем страницу и передаем ей драйвер
        firstPage = new FirstPage(driver);
    }

    @Test
    public void checkAccordionQuestions() throws Exception {

        // Вызываем методы действий страницы по индексу шага
        firstPage.scrollAndClickQuestion(index);
        String actualText = firstPage.getAnswerText(index);

        // Проверяем
        Assert.assertEquals("Текст ответа не совпадает!", expectedText, actualText);
    }

    @After
    public void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }
}