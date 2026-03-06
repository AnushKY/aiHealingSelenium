package core;

import org.openqa.selenium.By;

public class HealingResult {
	private final By locator;
    private final int confidence;

    public HealingResult(By locator, int confidence) {
        this.locator = locator;
        this.confidence = confidence;
    }

    public By getLocator() {
        return locator;
    }

    public int getConfidence() {
        return confidence;
    }
}
