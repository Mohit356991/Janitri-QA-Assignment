package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

public class LoginPage {
    private WebDriver driver;

    private By userIdField = By.id("username"); 
    private By passwordField = By.id("password"); 
    private By loginButton = By.id("loginBtn"); 
    private By eyeIcon = By.cssSelector(".eye-icon"); 
    private By errorMsg = By.cssSelector(".error-message"); 

    public LoginPage(WebDriver driver) {
        this.driver = driver;
    }

    public void enterUserId(String userId) {
        driver.findElement(userIdField).clear();
        driver.findElement(userIdField).sendKeys(userId);
    }

    public void enterPassword(String password) {
        driver.findElement(passwordField).clear();
        driver.findElement(passwordField).sendKeys(password);
    }

    public void clickLogin() {
        driver.findElement(loginButton).click();
    }

    public void togglePasswordVisibility() {
        driver.findElement(eyeIcon).click();
    }

    public boolean isLoginButtonEnabled() {
        return driver.findElement(loginButton).isEnabled();
    }

    public String getErrorMessage() {
        return driver.findElement(errorMsg).getText();
    }

    public boolean isPasswordMasked() {
        WebElement passwordElement = driver.findElement(passwordField);
        return passwordElement.getAttribute("type").equals("password");
    }
}