package core;

import java.io.File;
import java.util.HashMap;
import java.util.Map;

import org.openqa.selenium.By;

import com.fasterxml.jackson.databind.ObjectMapper;



public class JsonLocatorStore {

	private static final String FILE = "healed-locators.json";
    private static final ObjectMapper mapper = new ObjectMapper();

    public static void save(String key, By locator, int confidence) {
        try {
            Map<String, Object> data = read();

            Map<String, Object> entry = new HashMap<>();
            entry.put("xpath", locator.toString().replace("By.xpath: ", ""));
            entry.put("confidence", confidence);

            data.put(key, entry);

            mapper.writerWithDefaultPrettyPrinter()
                  .writeValue(new File(FILE), data);

        } catch (Exception ignored) {}
    }

    public static By get(String key) {
        try {
            Map<String, Object> data = read();

            if (data.containsKey(key)) {
                Map<String, String> entry =
                        (Map<String, String>) data.get(key);

                return By.xpath(entry.get("xpath"));
            }

        } catch (Exception ignored) {}

        return null;
    }

    private static Map<String, Object> read() {
        try {
            File file = new File(FILE);
            if (!file.exists()) return new HashMap<>();
            return mapper.readValue(file, HashMap.class);
        } catch (Exception e) {
            return new HashMap<>();
        }
    }
	
}
