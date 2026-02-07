package com.proyectofinal.pages;

import org.openqa.selenium.By;

public class PIMPage extends BasePage {

    private final By employeeNameInput = By.xpath("//input[@placeholder='Type for hints...']");
    private final By searchButton = By.cssSelector("button[type='submit']");
    private final By tableRows = By.cssSelector(".oxd-table-body .oxd-table-card");
    private final By noRecordsMessage = By.xpath("//span[text()='No Records Found']");

    public boolean isOnPIMPage() {
        return isElementVisible(searchButton);
    }

    public void searchEmployeeByName(String name) {
        type(employeeNameInput, name);
        click(searchButton);
    }

    public boolean hasResults() {
        try {
            wait.until(driver ->
                    driver.findElements(tableRows).size() > 0 ||
                            driver.findElements(noRecordsMessage).size() > 0
            );
            return driver.findElements(tableRows).size() > 0;
        } catch (Exception e) {
            return false;
        }
    }


    public boolean isNoRecordsDisplayed() {
        return isElementVisible(noRecordsMessage);
    }
}

