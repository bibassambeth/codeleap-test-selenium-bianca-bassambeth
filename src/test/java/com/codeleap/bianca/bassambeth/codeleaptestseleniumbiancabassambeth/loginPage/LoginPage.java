package com.codeleap.bianca.bassambeth.codeleaptestseleniumbiancabassambeth.loginPage;

import com.codeborne.selenide.SelenideElement;

import static com.codeborne.selenide.Selenide.$;

public class LoginPage {
    public SelenideElement UsernameField = $("[name='username']");
    public SelenideElement ButtonEnter = $("button");
}
