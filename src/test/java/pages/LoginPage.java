package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

import core.SelfHealingDriver;

public class LoginPage {

	private final SelfHealingDriver driver;

    public LoginPage(SelfHealingDriver driver) {
        this.driver = driver;
    }

    // Original locators (may break)
    private final By usernameInput = By.id("username");
    private final By passwordInput = By.id("password");
    private final By loginButton = By.id("loginBtn");

    public void enterUsername(String username) {
        driver.find(usernameInput, "username input")
                .sendKeys(username);
    }

    public void enterPassword(String password) {
        driver.find(passwordInput, "password input")
                .sendKeys(password);
    }

    public void clickLogin() {
        driver.find(loginButton, "login button")
                .click();
    }

    public void login(String username, String password) {
        enterUsername(username);
        enterPassword(password);
        clickLogin();
    }
	
}
