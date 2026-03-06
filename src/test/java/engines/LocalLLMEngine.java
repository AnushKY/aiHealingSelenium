package engines;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

import core.HealingEngine;

public class LocalLLMEngine implements HealingEngine {

	 @Override
	    public By heal(WebDriver driver, String description) {

	        String html = driver.findElement(By.tagName("body"))
	                            .getAttribute("outerHTML");
	        By xpath = LocalLLMClient.findBestMatch(html, description);
	        return xpath;
	    }
}
