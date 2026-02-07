package com.proyectofinal.pages;

import org.openqa.selenium.By;

public class LoginPage extends BasePage {

    private final By usernameInput = By.name("username");
    private final By passwordInput = By.name("password");
    private final By loginButton = By.cssSelector("button[type='submit']");
    private final By errorMessage = By.cssSelector(".oxd-alert-content-text");

    public void goTo() {
        driver.get("https://opensource-demo.orangehrmlive.com/");
    }

    public void enterUserName(String username) {
        type(usernameInput, username);
    }

    public void enterPassword(String password) {
        type(passwordInput, password);
    }

    public void loginAs(String username, String password) {
        enterUserName(username);
        enterPassword(password);
        click(loginButton);
    }

    public boolean isOnLoginPage() {
        return isElementVisible(loginButton);
    }

    public boolean isErrorDisplayed() {
        return isElementVisible(errorMessage);
    }
}

