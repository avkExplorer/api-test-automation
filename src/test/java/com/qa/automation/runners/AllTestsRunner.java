package com.qa.automation.runners;

import io.cucumber.junit.Cucumber;
import io.cucumber.junit.CucumberOptions;
import org.junit.runner.RunWith;

@RunWith(Cucumber.class)
@CucumberOptions(
        features = "src/test/resources/features",
        glue = {
                "com.qa.automation.stepdefinitions",
                "com.qa.automation.hooks"
        },
        plugin = {
                "pretty",
                "html:build/reports/cucumber/all-tests-report.html",
                "json:build/reports/cucumber/all-tests-report.json"
        },
        monochrome = true
)
public class AllTestsRunner {
}
