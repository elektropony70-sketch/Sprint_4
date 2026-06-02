package org.example.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class FirstPage {
    private final WebDriver driver;

    public FirstPage(WebDriver driver) {
        this.driver = driver;
    }

    //Важный вопрос Сколько это стоит? И как оплатить?
    private final By questionPrice = By.id("accordion__heading-0");
    //Ответ
    private final By answerPrice = By.id("accordion__panel-0");

    //Важный вопрос Хочу сразу несколько самокатов! Так можно?
    private final By questionHowMany = By.id("accordion__heading-1");
    //Ответ
    private final By answerHowMany = By.id("accordion__panel-1");

    //Важный вопрос Как рассчитывается время аренды?
    private final By questionTimeRent = By.id("accordion__heading-2");
    //Ответ
    private final By answerTimeRent = By.id("accordion__panel-2");

    //Важный вопрос Можно ли заказать самокат прямо на сегодня?
    private final By questionToday = By.id("accordion__heading-3");
    //Ответ
    private final By answerToday = By.id("accordion__panel-3");

    //Важный вопрос Можно ли продлить заказ или вернуть самокат раньше?
    private final By questionReturn = By.id("accordion__heading-4");
    //Ответ
    private final By answerReturn = By.id("accordion__panel-4");

    //Важный вопрос Вы привозите зарядку вместе с самокатом?
    private final By questionPower = By.id("accordion__heading-5");
    //Ответ
    private final By answerPower = By.id("accordion__panel-5");

    //Важный вопрос Можно ли отменить заказ?
    private final By questionCancel = By.id("accordion__heading-6");
    //Ответ
    private final By answerCancel = By.id("accordion__panel-6");

    //Важный вопрос Я жизу за МКАДом, привезёте?
    private final By questionFarAway = By.id("accordion__heading-7");
    //Ответ
    private final By answerFarAway = By.id("accordion__panel-7");

    private By getQuestionLocator(int index) {
        switch (index) {
            case 0: return questionPrice;
            case 1: return questionHowMany;
            case 2: return questionTimeRent;
            case 3: return questionToday;
            case 4: return questionReturn;
            case 5: return questionPower;
            case 6: return questionCancel;
            case 7: return questionFarAway;
            default: throw new IllegalArgumentException("Некорректный индекс вопроса: " + index);
        }
    }

    private By getAnswerLocator(int index) {
        switch (index) {
            case 0: return answerPrice;
            case 1: return answerHowMany;
            case 2: return answerTimeRent;
            case 3: return answerToday;
            case 4: return answerReturn;
            case 5: return answerPower;
            case 6: return answerCancel;
            case 7: return answerFarAway;
            default: throw new IllegalArgumentException("Некорректный индекс ответа: " + index);
        }
    }


    // Публичный метод скролла
    public void scrollAndClickQuestion(int index) throws Exception {
        By questionLocator = getQuestionLocator(index);
        WebElement questionButton = driver.findElement(questionLocator);

        ((org.openqa.selenium.JavascriptExecutor) driver)
                .executeScript("arguments[0].scrollIntoView(true);", questionButton);

        //Пауза для завершения скролла
        questionButton.click();
    }

    // Ждем ответ и собираем текст
    public String getAnswerText(int index) {
        By answerLocator = getAnswerLocator(index);
        WebElement answerElement = new WebDriverWait(driver, Duration.ofSeconds(5))
                .until(ExpectedConditions.visibilityOfElementLocated(answerLocator));
        return answerElement.getText();
    }


}
