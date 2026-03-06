package core;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

public class HealingValidator {

	public static HealingResult validate(WebDriver driver, By locator) {

        String xpath = locator.toString().replace("By.xpath: ", "");
        int score = 0;

        List<WebElement> matches = driver.findElements(By.xpath(xpath));

        if (matches.size() == 1) {
            score += 40;
        } else {
            throw new RuntimeException("XPath not unique: " + xpath);
        }

        WebElement element = matches.get(0);

        if (element.isDisplayed()) score += 20;
        if (element.isEnabled()) score += 10;

        if (xpath.contains("@id") || xpath.contains("@name"))
            score += 20;

        if (xpath.contains("contains(text()"))
            score += 10;

        return new HealingResult(locator, score);
    }
}
