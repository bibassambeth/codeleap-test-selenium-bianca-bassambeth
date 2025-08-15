package com.codeleap.bianca.bassambeth.codeleaptestseleniumbiancabassambeth.feedPage;

import com.codeborne.selenide.Configuration;
import com.codeborne.selenide.logevents.SelenideLogger;
import com.codeleap.bianca.bassambeth.codeleaptestseleniumbiancabassambeth.loginPage.LoginPage;
import io.qameta.allure.selenide.AllureSelenide;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebElement;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

import static com.codeborne.selenide.Selenide.*;

public class FeedPageTest {

    FeedPage feedPage = new FeedPage();
    LoginPage loginPage = new LoginPage();

    String txtTitle = "Text title";
    String txtContent = "Text content test test";

    @BeforeAll
    public static void setUpAll() {
        Configuration.browserSize = "1280x800";
        SelenideLogger.addListener("allure", new AllureSelenide());
    }

    @BeforeEach
    public void setUp() {
        open("http://localhost:3000/feed");
    }

    @Test
    public void redirectIfNotLogged() {
        // Check username
        assertEquals("Sign Up | CodeLeap Network", webdriver().object().getTitle());
        closeWebDriver();
    }

    @Test
    public void checkInitialState() {
        doLogin();

        // Check initial state
        assertTrue(feedPage.titleFeed.exists());
        assertTrue(feedPage.titleFeed.text().isEmpty());

        // Check initial state
        assertTrue(feedPage.contentFeed.exists());
        assertTrue(feedPage.contentFeed.text().isEmpty());

        assertTrue(feedPage.buttonCreate.exists());
        assertFalse(feedPage.buttonCreate.isEnabled());

        assertTrue(feedPage.buttonLogout.exists());
        assertTrue(feedPage.buttonLogout.isEnabled());

        assertTrue(feedPage.pagination.exists());

        closeWebDriver();
    }

    @Test
    public void logout() {
        doLogin();

        feedPage.buttonLogout.click();

        String url = "http://localhost:3000/";
        assertEquals(url, webdriver().driver().url());

        closeWebDriver();
    }

    @Test
    public void postMessage() throws InterruptedException {
        doLogin();
        Thread.sleep(1000);

        feedPage.titleFeed.sendKeys(txtTitle);
        feedPage.contentFeed.sendKeys(txtContent);
        feedPage.buttonCreate.click();

        List<WebElement> sectionChildren = feedPage.postSection.findElements(By.cssSelector("p"));
        int initialPostSize = sectionChildren.size();

        Thread.sleep(1000);

        List<WebElement> futureSectionChildren = feedPage.postSection.findElements(By.cssSelector("p"));
        int finalPostSize = futureSectionChildren.size();

        assertEquals(initialPostSize, finalPostSize);

        closeWebDriver();
    }

    @Test
    public void postMessageContentBlank() {
        doLogin();

        feedPage.titleFeed.sendKeys(txtTitle);
        assertFalse(feedPage.buttonCreate.isEnabled());

        closeWebDriver();
    }

    @Test
    public void postMessageTitleBlank() {
        doLogin();

        feedPage.contentFeed.sendKeys(txtContent);
        assertFalse(feedPage.buttonCreate.isEnabled());

        closeWebDriver();
    }

    @Test
    public void editPost() throws InterruptedException {
        doLogin();
        Thread.sleep(1000);

        feedPage.buttonEdit.click();

        Thread.sleep(1000);

        boolean modalExists = feedPage.modalEdit.isDisplayed();
        assertTrue(modalExists);

        String editTitleText = feedPage.titleEdit.getAttribute("value");
        String editContentText = feedPage.contentEdit.getAttribute("value");

        String titlePost = feedPage.titlePost.getText();
        String txtPost = feedPage.txtPost.getText();

        assertEquals(editTitleText, titlePost);
        assertEquals(editContentText, txtPost);

        clearEditInputs();
        assertFalse(feedPage.buttonEdit.isEnabled());

        sendKeysEditInputs(txtTitle, txtContent);

        feedPage.editButton.click();

        Thread.sleep(500);

        boolean futureModalExists = feedPage.modalEdit.isDisplayed();
        assertFalse(futureModalExists);
        assertTrue(feedPage.successEditToast.isDisplayed());

        closeWebDriver();
    }

    @Test
    public void deletePost() throws InterruptedException {
        doLogin();
        Thread.sleep(1000);

        feedPage.deleteButton.click();
        boolean modalExists = feedPage.modalEdit.isDisplayed();
        assertTrue(modalExists);

        Thread.sleep(1000);

        feedPage.modalDeleteCancelButton.click();

        boolean futureModalExists = feedPage.modalEdit.isDisplayed();
        assertFalse(futureModalExists);

        feedPage.deleteButton.click();
        feedPage.modalDeleteOkButton.click();
        Thread.sleep(500);
        assertTrue(feedPage.successEditToast.isDisplayed());

        closeWebDriver();
    }

    private void clearEditInputs() {
        feedPage.titleEdit.clear();
        feedPage.contentFeed.clear();
    }

    private void sendKeysEditInputs(String editTitleText, String editContentText) {
        feedPage.titleEdit.sendKeys(editTitleText);
        feedPage.contentEdit.sendKeys(editContentText);
    }

    private void doLogin() {
        String txtUsername = "Bianca";
        loginPage.UsernameField.sendKeys(txtUsername);
        loginPage.ButtonEnter.click();
    }
}
