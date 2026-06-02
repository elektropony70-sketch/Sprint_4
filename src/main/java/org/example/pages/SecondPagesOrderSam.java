package org.example.pages;
import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class SecondPagesOrderSam {

    private final WebDriver driver;
    private WebDriverWait wait;

    public SecondPagesOrderSam(WebDriver driver) {
        this.driver = driver;
        if (driver != null) {
            this.wait = new WebDriverWait(driver, Duration.ofSeconds(5));
        }
    }

    //Кнопка заказать вверху
    private final By topOrderButton = By.xpath("//div[contains(@class, 'Header_Nav')]/button[text()='Заказать']");

    //Кнопка заказать внизу
    private final By bottomOrderButton = By.xpath("//div[contains(@class, 'Home_FinishButton')]/button[text()='Заказать']");


    //Анкета

    //Имя
    private final By firstName = By.cssSelector("input[placeholder='* Имя']");
    // Фамилия
    private final By lastName = By.cssSelector("input[placeholder='* Фамилия']");
    // Адрес
    private final By address = By.cssSelector("input[placeholder='* Адрес: куда привезти заказ']");
    // Станция
    private final By metro = By.className("select-search__input");
    // Телефон
    private final By foneNumber = By.cssSelector("input[placeholder='* Телефон: на него позвонит курьер']");
    // Кнопка далее
    private final By dalee = By.xpath("//button[text()='Далее']");


    //Аренда заголовок
    private final By proRent = By.xpath("//div[text()='Про аренду']");

    //Дата поле
    private final By dateRent = By.cssSelector("input[placeholder='* Когда привезти самокат']");

    //Список дней аренды
    private final By termDropTime = By.className("Dropdown-arrow");

    //Выбор из списка аренды
    private final By timeRentSumcat = By.xpath(".//div[@class='Dropdown-option' and text()='двое суток']");

    //Кнопка заказать
    private final By finalOrderButton = By.xpath("//div[contains(@class, 'Order_Buttons')]/button[text()='Заказать']");


    //Форма готового заказа
    private final By redyRent = By.xpath("//button[text()='Да']");

    // Заголовок окна завершения заказа
    private final By readyRentHeader = By.className("Order_ModalHeader__3FDaJ");



    //МЕТОДЫ РАБОТЫ

    // Клик по верхней кнопке
    public void clickTopOrderButton() {
        scrollToAndClickOrderButton(topOrderButton); // Вызываем метод со скроллом
    }


    // Клик по нижней кнопке
    public void clickBottomOrderButton() {
        scrollToAndClickOrderButton(bottomOrderButton); // Вызываем метод со скроллом
    }

    // Метод для скролла и клика
    private void scrollToAndClickOrderButton(By orderButtonLocator) {
        WebElement btn = driver.findElement(orderButtonLocator);

        ((org.openqa.selenium.JavascriptExecutor) driver)
                .executeScript("arguments[0].scrollIntoView(true);", btn);

        if (this.wait == null) {
            this.wait = new WebDriverWait(driver, Duration.ofSeconds(5));
        }

        wait.until(ExpectedConditions.elementToBeClickable(btn)).click();
    }
    //Заполняем анкету
    public void fillUserForm(String name, String surname, String userAddress, String phone) {
        driver.findElement(firstName).sendKeys(name);
        driver.findElement(lastName).sendKeys(surname);
        driver.findElement(address).sendKeys(userAddress);

        driver.findElement(metro).click();
        driver.findElement(metro).sendKeys(Keys.DOWN, Keys.ENTER);

        driver.findElement(foneNumber).sendKeys(phone);
        driver.findElement(dalee).click();
    }
    //Заполняем аренду
    public void fillRentForm(String dateText) throws Exception {
        wait.until(ExpectedConditions.visibilityOfElementLocated(proRent));
        driver.findElement(dateRent).sendKeys(dateText, Keys.ENTER);
        driver.findElement(proRent).click();
        driver.findElement(termDropTime).click();
        wait.until(ExpectedConditions.elementToBeClickable(timeRentSumcat)).click();
        driver.findElement(finalOrderButton).click();
    }

    public void confirmOrder() {
        wait.until(ExpectedConditions.elementToBeClickable(redyRent)).click();
    }


    public String getFinalSuccessText() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(readyRentHeader)).getText();
    }
}