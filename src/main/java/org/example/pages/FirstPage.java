package org.example.pages;

import org.openqa.selenium.By;

public class FirstPage {

    //Важный вопрос Сколько это стоит? И как оплатить?
    public By vagVoprosPriceMost = By.id("accordion__heading-0");
    //Ответ
    public By otvetPriceMost = By.id("accordion__panel-0");

    //Важный вопрос Хочу сразу несколько самокатов! Так можно?
    public By vagVoprosHowManySamoc = By.id("accordion__heading-1");
    //Ответ
    public By otvetHowManySamoc = By.id("accordion__panel-1");

    //Важный вопрос Как рассчитывается время аренды?
    public By vagVoprosTimeRent = By.id("accordion__heading-2");
    //Ответ
    public By otvetTimeRent = By.id("accordion__panel-2");

    //Важный вопрос Можно ли заказать самокат прямо на сегодня?
    public By vagVoprosSamocToday = By.id("accordion__heading-3");
    //Ответ
    public By otvetSamocToday = By.id("accordion__panel-3");

    //Важный вопрос Можно ли продлить заказ или вернуть самокат раньше?
    public By vagVoprosReturnSamoc = By.id("accordion__heading-4");
    //Ответ
    public By otvetReturnSamoc = By.id("accordion__panel-4");

    //Важный вопрос Вы привозите зарядку вместе с самокатом?
    public By vagVoprosGerPower = By.id("accordion__heading-5");
    //Ответ
    public By otvetGerPower = By.id("accordion__panel-5");

    //Важный вопрос Можно ли отменить заказ?
    public By vagVoprosCansel = By.id("accordion__heading-6");
    //Ответ
    public By otvetCansel = By.id("accordion__panel-6");

    //Важный вопрос Я жизу за МКАДом, привезёте?
    public By vagVoprosFarFarAway = By.id("accordion__heading-7");
    //Ответ
    public By otvetFarFarAway = By.id("accordion__panel-7");
}
