package org.cucumber.options;

import io.cucumber.junit.Cucumber;
import io.cucumber.junit.CucumberOptions;
import org.junit.runner.RunWith;

@RunWith(Cucumber.class)
@CucumberOptions(
        features = "src/test/java/org/features",
        glue = {"org.stepDefinitions"},
        plugin = {"pretty", "json:target/jsonReports/cucumber-report.json"},
        monochrome = true,
        tags = ""
)
public class TestRunner {
}