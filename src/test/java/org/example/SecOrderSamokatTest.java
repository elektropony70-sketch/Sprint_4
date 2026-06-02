package org.example;

import org.example.pages.SecondPagesOrderSam;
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

// Включаем параметризацию
@RunWith(Parameterized.class)
public class OrderSamokatTest {
    private WebDriver driver;
    private SecondPagesOrderSam secondPages;
    private final String buttonType;
    private final String buttonDescription;

    public OrderSamokatTest(String buttonType, String buttonDescription) {
        this.buttonType = buttonType;
        this.buttonDescription = buttonDescription;
    }

    // Parameterized для двух обоих кнопак
    @Parameterized.Parameters
    public static Collection<Object[]> getButtonsData() {
        return Arrays.asList(new Object[][] {
                { "top","Верхняя кнопка заказа в хедере" },
                { "bottom","Нижняя кнопка заказа на странице" }
        });
    }

    @Before
    public void setUp() {
        driver = new ChromeDriver();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(3));
        driver.get("https://qa-scooter.praktikum-services.ru");

        secondPages = new SecondPagesOrderSam(driver);
    }

    @Test
    public void orderTest() throws Exception {
        //Кликаем по стартовой кнопке
        if ("top".equals(buttonType)) {
            secondPages.clickTopOrderButton();    // Клик по верхней кнопке
        } else {
            secondPages.clickBottomOrderButton(); // Клик по нижней кнопке
        }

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