package com.parabank.ui.pages;

import com.fasterxml.jackson.databind.JsonNode;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class RegisterPage {
    private WebDriver driver;

    private By firstNameInput = By.id("customer.firstName");
    private By lastNameInput = By.id("customer.lastName");
    private By addressInput = By.id("customer.address.street");
    private By cityInput = By.id("customer.address.city");
    private By stateInput = By.id("customer.address.state");
    private By zipCodeInput = By.id("customer.address.zipCode");
    private By phoneInput = By.id("customer.phoneNumber");
    private By ssnInput = By.id("customer.ssn");
    private By usernameInput = By.id("customer.username");
    private By passwordInput = By.id("customer.password");
    private By confirmInput = By.id("repeatedPassword");
    private By registerButton = By.xpath("//input[@value='Register']");

    public RegisterPage(WebDriver driver) { this.driver = driver; }

    public void open() {
        driver.get("https://parabank.parasoft.com/parabank/register.htm");
    }

    public void register(JsonNode data, String uniqueUser) {
        driver.findElement(firstNameInput).sendKeys(data.get("firstName").asText());
        driver.findElement(lastNameInput).sendKeys(data.get("lastName").asText());
        driver.findElement(addressInput).sendKeys(data.get("address").asText());
        driver.findElement(cityInput).sendKeys(data.get("city").asText());
        driver.findElement(stateInput).sendKeys(data.get("state").asText());
        driver.findElement(zipCodeInput).sendKeys(data.get("zipCode").asText());
        driver.findElement(phoneInput).sendKeys(data.get("phone").asText());
        driver.findElement(ssnInput).sendKeys(data.get("ssn").asText());
        driver.findElement(usernameInput).sendKeys(uniqueUser);
        driver.findElement(passwordInput).sendKeys(data.get("password").asText());
        driver.findElement(confirmInput).sendKeys(data.get("password").asText());
        driver.findElement(registerButton).click();
    }
}
