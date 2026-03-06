package core;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public interface HealingEngine {
	By heal(WebDriver driver, String elementDescription);
}
