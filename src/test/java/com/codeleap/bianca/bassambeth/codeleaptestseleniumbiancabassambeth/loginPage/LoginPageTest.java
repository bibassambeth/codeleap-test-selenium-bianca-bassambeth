package com.codeleap.bianca.bassambeth.codeleaptestseleniumbiancabassambeth.loginPage;

import com.codeborne.selenide.Configuration;
import com.codeborne.selenide.logevents.SelenideLogger;
import io.qameta.allure.selenide.AllureSelenide;
import org.junit.jupiter.api.*;

import static com.codeborne.selenide.Condition.*;
import static com.codeborne.selenide.WebDriverConditions.url;
import static org.junit.jupiter.api.Assertions.*;

import static com.codeborne.selenide.Selenide.*;

public class LoginPageTest {
    LoginPage loginPage = new LoginPage();

    @BeforeAll
    public static void setUpAll() {
        Configuration.browserSize = "1280x800";
        SelenideLogger.addListener("allure", new AllureSelenide());
    }

    @BeforeEach
    public void setUp() {
        open("http://localhost:3000/");
    }

    @Test
    public void initialStatePage() {
        // Check username
        loginPage.UsernameField.shouldBe(visible);
        loginPage.UsernameField.shouldBe(enabled);
        loginPage.UsernameField.shouldBe(empty);

        loginPage.ButtonEnter.shouldBe(visible);
        loginPage.ButtonEnter.shouldBe(disabled);

        closeWebDriver();
    }

    @Test
    public void acceptEmpty() throws InterruptedException {
        loginPage.UsernameField.sendKeys("");
        assertFalse(loginPage.ButtonEnter.isEnabled());

        Thread.sleep(3000);

        loginPage.UsernameField.sendKeys(" ");
        assertFalse(loginPage.ButtonEnter.isEnabled());

        Thread.sleep(3000);


        loginPage.UsernameField.clear();
        loginPage.UsernameField.sendKeys("\\|>");
        assertFalse(loginPage.ButtonEnter.isEnabled());

        closeWebDriver();
    }

    @Test
    public void signIn() throws InterruptedException {
        loginPage.UsernameField.click();

        String txtUsername = "Bianca";
        loginPage.UsernameField.sendKeys(txtUsername);
        loginPage.UsernameField.shouldHave(attribute("value", txtUsername));
        loginPage.ButtonEnter.click();

        Thread.sleep(1000);
        webdriver().shouldHave(url("http://localhost:3000/feed"));

        closeWebDriver();
    }
}
