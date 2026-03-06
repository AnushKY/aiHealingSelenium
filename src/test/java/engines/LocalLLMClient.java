package engines;

import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;

public class LocalLLMClient {

	private static final String OLLAMA_URL = "http://localhost:11434/api/generate";
    private static final ObjectMapper mapper = new ObjectMapper();

    public static By findBestMatch(String html, String elementName) {

        try {
            String prompt = buildPrompt(html, elementName);
            String response = callOllama(prompt);
            String xpath = extractXPath(response);
            return By.xpath(xpath);
        } catch (Exception e) {
            throw new RuntimeException("Local LLM healing failed", e);
        }
    }

//    private static String buildPrompt(String html, String elementName) {
//        return """
//                You are a Selenium test automation assistant.
//
//                From the HTML below, find the best XPath for the element named "%s".
//
//                Rules:
//                - Return ONLY a valid XPath
//                - No explanation
//                - Prefer visible web elements
//                - Use contains(text()) when possible
//
//                HTML:
//                %s
//                """.formatted(elementName, html);
//    }
    
    private static String buildPrompt(String htmlSnippet, String elementName) {
        return """
            You are an expert Selenium test automation engineer.

            Your task is to identify the BEST XPath locator for a web element.

            Target element details:
            - Logical name: "%s"
            - Expected purpose: user interaction (click or type)

            Rules (VERY IMPORTANT):
            1. Return ONLY ONE valid XPath
            2. Do NOT include explanations, markdown, or quotes
            3. Prefer attributes in this order:
               id > name > aria-label > placeholder > visible text
            4. Avoid dynamic or index-based XPath
            5. XPath must uniquely identify the element

            Context HTML:
            %s

            Return the BEST XPath:
            """.formatted(elementName, htmlSnippet);
    }

    private static String callOllama(String prompt) throws Exception {

        String body = """
                {
                  "model": "mistral",
                  "prompt": %s,
                  "stream": false
                }
                """.formatted(mapper.writeValueAsString(prompt));

        HttpRequest request = HttpRequest.newBuilder()
                .uri(URI.create(OLLAMA_URL))
                .header("Content-Type", "application/json")
                .POST(HttpRequest.BodyPublishers.ofString(body))
                .build();

        HttpClient client = HttpClient.newHttpClient();
        HttpResponse<String> response =
                client.send(request, HttpResponse.BodyHandlers.ofString());

        return response.body();
    }

    private static String extractXPath(String response) throws Exception {
        JsonNode root = mapper.readTree(response);
        String xpathResponse = root.path("response").asText().trim();
        String xpath = extractXPathFromRepsonse(xpathResponse);
        return xpath;
    }
    
    private static String extractXPathFromRepsonse(String response) {

        // 1️⃣ Try extracting XPath inside backticks
        Pattern backtickPattern = Pattern.compile("`(//[^`]+)`");
        Matcher backtickMatcher = backtickPattern.matcher(response);

        if (backtickMatcher.find()) {
            return backtickMatcher.group(1).trim();
        }

        // 2️⃣ Fallback: extract first XPath starting with //
        Pattern xpathPattern = Pattern.compile("(//[^\\s\"']+.*?)(?=\\n|$)");
        Matcher xpathMatcher = xpathPattern.matcher(response);

        if (xpathMatcher.find()) {
            return xpathMatcher.group(1).trim();
        }

        throw new RuntimeException("No valid XPath found in LLM response: " + response);
    }
	
	
}
