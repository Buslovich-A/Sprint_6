package org.example.pageobject;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class OrderForm1 {
    private WebDriver driver;

    private By orderForm1Header = By.className("Order_Header__BZXOb");
    private By nameField = By.xpath(".//input[@placeholder='* Имя']");
    private By surnameField = By.xpath(".//input[@placeholder='* Фамилия']");
    private By addressField = By.xpath(".//input[@placeholder='* Адрес: куда привезти заказ']");
    private By subwayStationField = By.xpath(".//input[@placeholder='* Станция метро']");
    private By phoneNumberField = By.xpath(".//input[@placeholder='* Телефон: на него позвонит курьер']");
    private By nextButton = By.xpath(".//div[starts-with(@class,'Order_NextButton')]//button[contains(@class,'Button_Button') and text()='Далее']");

    public OrderForm1(WebDriver driver) {
        this.driver = driver;
    }

    public void enterName(String name) {
        driver.findElement(nameField).sendKeys(name);
    }

    public void enterSurname(String surname) {
        driver.findElement(surnameField).sendKeys(surname);
    }

    public void enterAddress(String address) {
        driver.findElement(addressField).sendKeys(address);
    }

    public void clickSubwayStationField() {
        driver.findElement(subwayStationField).click();
    }

    public void selectSubwayStation(String stationName) {
        clickSubwayStationField();
        By subwayStationName = By.xpath(".//div[@class='select-search__select']//div[text()='"+ stationName +"']");
        driver.findElement(subwayStationName).click();
    }

    public void enterPhoneNumber(String phoneNumber) {
        driver.findElement(phoneNumberField).sendKeys(phoneNumber);
    }

    public void clickNextButton() {
        driver.findElement(nextButton).click();
    }

    public By getOrderForm1Header() {
        return orderForm1Header;
    }
}