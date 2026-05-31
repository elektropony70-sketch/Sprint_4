package org.example.pages;
import org.openqa.selenium.By;

public class SecondPages {

    //Анкета

    //Имя
    public By firstName = By.cssSelector("input[placeholder='* Имя']");
    // Фамилия
    public By lastName = By.cssSelector("input[placeholder='* Фамилия']");
    // Адрес
    public By address = By.cssSelector("input[placeholder='* Адрес: куда привезти заказ']");
    // Станция
    public By metro = By.className("select-search__input");
    // Телефон
    public By foneNumber = By.cssSelector("input[placeholder='* Телефон: на него позвонит курьер']");
    // Кнопка далее
    public By dalee = By.xpath("//button[text()='Далее']");


    //Аренда заголовок
    public By proRent = By.xpath("//div[text()='Про аренду']");

    //Дата поле
    public By dateRent = By.cssSelector("input[placeholder='* Когда привезти самокат']");

    //Список дней аренды
    public By termDropTime = By.className("Dropdown-arrow");

    //Выбор из списка аренды
    public By timeRentSumcat = By.xpath(".//div[@class='Dropdown-option' and text()='двое суток']");

    //Кнопка заказать
    public By finalOrderButton = By.xpath("//div[contains(@class, 'Order_Buttons')]/button[text()='Заказать']");


    //Форма готового заказа
    public By redyRent = By.xpath("//button[text()='Да']");
}