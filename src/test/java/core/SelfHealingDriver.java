package core;

import java.util.NoSuchElementException;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

public class SelfHealingDriver {

	private final WebDriver driver;
    private final HealingEngine engine;

    public SelfHealingDriver(WebDriver driver, HealingEngine engine) {
        this.driver = driver;
        this.engine = engine;
    }

    public WebElement find(By locator, String description) {
        try {
            return driver.findElement(locator);
        } catch (Exception e) {

            // 1️⃣ Try cached
            By cached = JsonLocatorStore.get(description);
            if (cached != null) {
                return driver.findElement(cached);
            }

            // 2️⃣ Heal
            By healed = engine.heal(driver, description);

            HealingResult result =
                    HealingValidator.validate(driver, healed);

            if (result.getConfidence() < 60) {
                throw new RuntimeException("Low confidence healing");
            }

            JsonLocatorStore.save(description,
                    result.getLocator(),
                    result.getConfidence());

            return driver.findElement(result.getLocator());
        }
    }
	
}
