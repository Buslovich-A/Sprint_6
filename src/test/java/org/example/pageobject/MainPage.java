package org.example.pageobject;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import java.time.Duration;

public class MainPage {
    private WebDriver driver;

    // Кнопка согласия с cookies
    private By acceptCookies = By.id("rcc-confirm-button");
    // Заголовок страницы
    private By mainHeader = By.className("Home_Header__iJKdX");
    // Кнопка «Заказать» верхняя
    private By topOrderButton = By.xpath(".//div[starts-with(@class,'Header_Nav')]//button[contains(@class,'Button_Button') and text()='Заказать']");
    // Кнопка «Заказать» нижняя
    private By bottomOrderButton = By.xpath(".//button[contains(@class, 'Button_Middle') and text()='Заказать']");
    // Заголовок «Вопросы о важном»
    private By FaqHeader = By.className("Home_SubHeader__zwi_E");

     // Конструктор класса MainPage
    public MainPage(WebDriver driver){
        this.driver = driver;
    }

    // Методы для элементов главной страницы
    public void clickAcceptCookiesButton() {
        driver.findElement(acceptCookies).click();
    }

    public void clickTopOrderButton() {
        driver.findElement(topOrderButton).click();
    }

    public void scrollToFaq() {
        WebElement element = driver.findElement(By.id("accordion__heading-7"));
        ((JavascriptExecutor)driver).executeScript("arguments[0].scrollIntoView();", element);
    }

    public void clickBottomOrderButton() {
        WebElement element = driver.findElement(bottomOrderButton);
        ((JavascriptExecutor)driver).executeScript("arguments[0].scrollIntoView();", element);
        element.click();
    }

    public void clickAccordionItem(int itemIndex) {
        By accordionItem = By.id("accordion__heading-" + itemIndex);
        driver.findElement(accordionItem).click();
    }

    public String getAccordionItemText(int textIndex) {
        By itemText = By.id("accordion__panel-" + textIndex);
        new WebDriverWait(driver, Duration.ofSeconds(3))
                .until(ExpectedConditions.visibilityOfElementLocated(itemText));
        return driver.findElement(itemText).getText();
    }

    public By getMainHeader() {
        return mainHeader;
    }
}