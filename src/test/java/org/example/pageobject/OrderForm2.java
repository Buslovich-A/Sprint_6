package org.example.pageobject;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;

public class OrderForm2 {
    private WebDriver driver;

    private By orderForm2Header = By.className("Order_Header__BZXOb");
    private By deliveryDateField = By.xpath(".//input[@placeholder='* Когда привезти самокат']");
    private By rentPeriod = By.className("Dropdown-placeholder");
    private By comment = By.xpath(".//input[@placeholder='Комментарий для курьера']");
    private By orderButton = By.xpath(".//div[@class='Order_Buttons__1xGrp']//button[contains(@class,'Button_Button__ra12g') and text()='Заказать']");
    private By confirmOrderButton = By.xpath(".//button[contains(@class,'Button_Button__ra12g') and text()='Да']");
    private By orderConfirmationHeader = By.xpath(".//div[@class='Order_ModalHeader__3FDaJ' and text()='Заказ оформлен']");

    public OrderForm2(WebDriver driver){
        this.driver = driver;
    }

    public void setDeliveryDate(String deliveryDate) {
        driver.findElement(deliveryDateField).sendKeys(deliveryDate);
        driver.findElement(deliveryDateField).sendKeys(Keys.ENTER);
    }

    public void clickRentPeriod() {
        driver.findElement(rentPeriod).click();
    }

    public void selectRentPeriod(String rentPeriod) {
        clickRentPeriod();
        driver.findElement(By.xpath(".//div[@class='Dropdown-option' and text()='"+ rentPeriod +"']")).click();
    }

    public void selectColor(String color) {
        driver.findElement(By.xpath(".//label[starts-with(@class, 'Checkbox_Label') and text()='" + color + "']")).click();
    }

    public void enterComment(String commentText) {
        driver.findElement(comment).sendKeys(commentText);
    }

    public void clickOrderButton() {
        driver.findElement(orderButton).click();
    }

    public void clickConfirmOrderButton() {
        driver.findElement(confirmOrderButton).click();
    }

    public String getConfirmationText() {
        return driver.findElement(orderConfirmationHeader).getText();
    }

    public By getOrderForm2Header() {
        return orderForm2Header;
    }
}