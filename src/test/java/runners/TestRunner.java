package runners;

import io.cucumber.junit.Cucumber;
import io.cucumber.junit.CucumberOptions;
import org.junit.runner.RunWith;

@RunWith(Cucumber.class)
@CucumberOptions(
        features = "src/test/resources/features",
        glue = "stepdefinitions",
        plugin = {"pretty"}
)
public class TestRunner {

	//Before running this runner file make sure to start Ollama LLM server
	//Steps to start ollama
	//1. open cmd prompt and type ollama pull mistral ---- one time activity
	//2. ollama run mistral
	
	
}
 