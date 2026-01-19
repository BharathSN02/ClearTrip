package runner;

import org.junit.runner.RunWith;

import io.cucumber.junit.Cucumber;
import io.cucumber.junit.CucumberOptions;

@RunWith (Cucumber.class)
@CucumberOptions(features = "Feature", glue = "stepDefinitions", plugin = {"pretty","html:target/cucumberHTMLRep.html"})

public class TestRunner {

}
