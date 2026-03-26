package com.qa.automation.runners;

import io.cucumber.junit.Cucumber;
import io.cucumber.junit.CucumberOptions;
import org.junit.runner.RunWith;

@RunWith(Cucumber.class)
@CucumberOptions(
        features = "src/test/resources/features/jsonplaceholder",
        glue = {
                "com.qa.automation.stepdefinitions.jsonplaceholder",
                "com.qa.automation.stepdefinitions.common",
                "com.qa.automation.hooks"
        },
        plugin = {
                "pretty",
                "html:build/reports/cucumber/jsonplaceholder-report.html",
                "json:build/reports/cucumber/jsonplaceholder-report.json"
        },
        monochrome = true,
        tags = "@jsonplaceholder"
)
public class JsonPlaceholderApiTestRunner {
}
