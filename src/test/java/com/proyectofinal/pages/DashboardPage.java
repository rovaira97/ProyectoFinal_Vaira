package com.proyectofinal.pages;

import org.openqa.selenium.By;

public class DashboardPage extends BasePage {

    private final By pimMenu = By.xpath("//span[text()='PIM']");
    private final By userDropdown = By.cssSelector(".oxd-userdropdown-name");
    private final By logoutButton = By.xpath("//a[text()='Logout']");
    private final By header = By.cssSelector("h6.oxd-text");

    public boolean isOnDashboard() {
        return isElementVisible(header);
    }

    public String getHeaderText() {
        return getText(header);
    }

    public void goToPIM() {
        click(pimMenu);
        waitForUrlContains("/pim");
    }

    public void logout() {
        click(userDropdown);
        click(logoutButton);
    }
}
