package utils;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import core.SelfHealingDriver;
import engines.LocalLLMEngine;
import io.github.bonigarcia.wdm.WebDriverManager;

public class DriverFactory {

	private static WebDriver baseDriver;
    private static SelfHealingDriver healingDriver;

    public static void initDriver() {
    	WebDriverManager.chromedriver().setup();
        baseDriver = new ChromeDriver();

        baseDriver.manage().window().maximize();
        baseDriver.manage().timeouts()
                .implicitlyWait(Duration.ofSeconds(5));

        // Choose healing engine
        LocalLLMEngine engine = new LocalLLMEngine();

        healingDriver = new SelfHealingDriver(baseDriver, engine);
    }

    public static SelfHealingDriver getDriver() {
        return healingDriver;
    }

    public static WebDriver getBaseDriver() {
        return baseDriver;
    }

    public static void quitDriver() {
        if (baseDriver != null) {
            baseDriver.quit();
        }
    }
	
}
