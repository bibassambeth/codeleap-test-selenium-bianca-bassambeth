package com.codeleap.bianca.bassambeth.codeleaptestseleniumbiancabassambeth.feedPage;

import com.codeborne.selenide.SelenideElement;
import org.openqa.selenium.By;

import static com.codeborne.selenide.Selenide.$;

public class FeedPage {
    public SelenideElement titleFeed = $("input[name='title']");
    public SelenideElement contentFeed = $("textarea[name='content']");
    public SelenideElement buttonCreate = $("button[type='submit']");
    public SelenideElement buttonLogout = $("button:first-of-type");
    public SelenideElement postSection = $("section:first-of-type");
    public SelenideElement buttonEdit = $(By.xpath("//*[@id=\"__next\"]/div[2]/div/main/section/div[1]/div/div/button[2]"));
    public SelenideElement titleEdit = $(By.xpath("/html/body/div[4]/div/div/div/form/label[1]/input"));
    public SelenideElement contentEdit = $(By.xpath("/html/body/div[4]/div/div/div/form/label[2]/textarea"));
    public SelenideElement titlePost = $(By.xpath("//*[@id=\"__next\"]/div[2]/div/main/section/div[1]/div/h1"));
    public SelenideElement txtPost = $(By.xpath("//*[@id=\"__next\"]/div[2]/div/main/section/div[1]/section/div[2]/p"));
    public SelenideElement editButton = $(By.xpath("/html/body/div[4]/div/div/div/form/button"));
    public SelenideElement deleteButton = $(By.xpath("//*[@id=\"__next\"]/div[2]/div/main/section/div[1]/div/div/button[1]"));
    public SelenideElement modalEdit = $(By.className("react-modal-content"));
    public SelenideElement modalDelete = $(By.xpath("/html/body/div[4]/div/div/div"));
    public SelenideElement modalDeleteCancelButton = $(By.xpath("/html/body/div[4]/div/div/div/div/button[1]"));
    public SelenideElement modalDeleteOkButton = $(By.xpath("/html/body/div[4]/div/div/div/div/button[2]"));
    public SelenideElement pagination = $(By.xpath("//*[@id=\"__next\"]/div[2]/div/main/div"));
    public SelenideElement successEditToast = $("div[role='status']");
}
