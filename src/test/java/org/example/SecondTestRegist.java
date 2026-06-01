package org.example;

import org.example.pages.SecondPages;
import org.junit.After;
import org.junit.Assert;
import org.junit.Before;
import org.junit.Test;
import org.junit.runner.RunWith;
import org.junit.runners.Parameterized;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import java.time.Duration;
import java.util.Arrays;
import java.util.Collection;

// Включаем параметризацию
@RunWith(Parameterized.class)
public class SecondTestRegist {
    private WebDriver driver;
    private SecondPages secondPages;
    private static final SecondPages dummyPages = new SecondPages(null);

    // Параметр локатор стартовой кнопки заказа
    private final By startOrderButton;

    public SecondTestRegist(By startOrderButton) {
        this.startOrderButton = startOrderButton;
    }

    // Parameterized для двух прогонов теста
    @Parameterized.Parameters
    public static Collection<Object[]> getButtonsData() {
        return Arrays.asList(new Object[][] {
                //вверхняя кнопка
                {dummyPages.getTopOrderButton()},
                //Нижняя кнопка
                {dummyPages.getBottomOrderButton()}
        });
    }

    @Before
    public void setUp() {
        driver = new ChromeDriver();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(3));
        driver.get("https://qa-scooter.praktikum-services.ru");

        secondPages = new SecondPages(driver);
    }

    @Test
    public void orderTest() throws Exception {
        //Кликаем по стартовой кнопке
        secondPages.clickStartOrderButton(startOrderButton);

        //Заполняем анкету пользователя
        secondPages.fillUserForm("Саня", "Саратов", "Москва, ул. Ленина 1", "89991112233");

        //Заполняем форму аренды
        secondPages.fillRentForm("25.12.2026");

        //Подтверждаем заказ
        secondPages.confirmOrder();

        //Проверяем
        String successText = secondPages.getFinalSuccessText();
        Assert.assertTrue("Окно успешного заказа не появилось!", successText.contains("Заказ оформлен"));
    }

    @After
    public void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }
}