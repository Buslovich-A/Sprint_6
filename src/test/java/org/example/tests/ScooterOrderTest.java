package org.example.tests;

import org.example.pageobject.MainPage;
import org.example.pageobject.OrderForm1;
import org.example.pageobject.OrderForm2;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import java.time.Duration;
import org.junit.jupiter.params.ParameterizedTest;
import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.params.provider.Arguments;
import java.util.stream.Stream;
import org.junit.jupiter.params.provider.MethodSource;

public class ScooterOrderTest {
    private WebDriver driver;
    private MainPage mainPage;
    private OrderForm1 orderForm1;
    private OrderForm2 orderForm2;

    @BeforeEach
    public void setupOrderForm1() {
        ChromeOptions options = new ChromeOptions();
        options.addArguments("--no-sandbox", "--headless", "--disable-dev-shm-usage");
        driver = new ChromeDriver(options);
        mainPage = new MainPage(driver);
        orderForm1 = new OrderForm1(driver);
        orderForm2 = new OrderForm2(driver);
        driver.get("https://qa-scooter.education-services.ru/");
        new WebDriverWait(driver, Duration.ofSeconds(3))
                .until(ExpectedConditions.visibilityOfElementLocated(mainPage.getMainHeader()));
        driver.manage().window().maximize();
        mainPage.clickAcceptCookiesButton();
    }

    private static Stream<Arguments> provideOrderForm1TestData() {
        return Stream.of(
                Arguments.of("Андрей", "Буслов", "Захарова", "Лубянка", "+0295555555", "05.07.2026", "сутки", "чёрный жемчуг", "Позвоните за час"),
                Arguments.of("Анна Мария", "Петрова", "МОПРа", "Площадь Гагарина", "12345678901", "05.07.2027", "семеро суток", "серая безысходность", "")
        );
    }

    @ParameterizedTest
    @MethodSource("provideOrderForm1TestData")
    void orderScooterWithTopButton(String name, String surName, String address, String stationName, String phoneNumber, String deliveryDate, String rentPeriod, String color, String commentText) {
        mainPage.clickTopOrderButton();
        new WebDriverWait(driver, Duration.ofSeconds(3))
                .until(ExpectedConditions.visibilityOfElementLocated(orderForm1.getOrderForm1Header()));

        orderForm1.enterName(name);
        orderForm1.enterSurname(surName);
        orderForm1.enterAddress(address);
        orderForm1.selectSubwayStation(stationName);
        orderForm1.enterPhoneNumber(phoneNumber);
        orderForm1.clickNextButton();
        new WebDriverWait(driver, Duration.ofSeconds(3))
                .until(ExpectedConditions.visibilityOfElementLocated(orderForm2.getOrderForm2Header()));

        orderForm2.setDeliveryDate(deliveryDate);
        orderForm2.selectRentPeriod(rentPeriod);
        orderForm2.selectColor(color);
        orderForm2.enterComment(commentText);
        orderForm2.clickOrderButton();
        orderForm2.clickConfirmOrderButton();

        String actual = orderForm2.getConfirmationText();
        assertTrue(actual.contains("Заказ оформлен"));
    }

    @ParameterizedTest
    @MethodSource("provideOrderForm1TestData")
    void orderScooterWithBottomButton(String name, String surName, String address, String stationName, String phoneNumber, String deliveryDate, String rentPeriod, String color, String commentText) {
        mainPage.clickBottomOrderButton();
        new WebDriverWait(driver, Duration.ofSeconds(3))
                .until(ExpectedConditions.visibilityOfElementLocated(orderForm1.getOrderForm1Header()));

        orderForm1.enterName(name);
        orderForm1.enterSurname(surName);
        orderForm1.enterAddress(address);
        orderForm1.selectSubwayStation(stationName);
        orderForm1.enterPhoneNumber(phoneNumber);
        orderForm1.clickNextButton();
        new WebDriverWait(driver, Duration.ofSeconds(3))
                .until(ExpectedConditions.visibilityOfElementLocated(orderForm2.getOrderForm2Header()));

        orderForm2.setDeliveryDate(deliveryDate);
        orderForm2.selectRentPeriod(rentPeriod);
        orderForm2.selectColor(color);
        orderForm2.enterComment(commentText);
        orderForm2.clickOrderButton();
        orderForm2.clickConfirmOrderButton();

        String actual = orderForm2.getConfirmationText();
        assertTrue(actual.contains("Заказ оформлен"));
    }

    @AfterEach
    void teardown() {
        driver.quit();
    }
}