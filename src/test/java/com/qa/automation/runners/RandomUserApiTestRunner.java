package com.qa.automation.runners;

import io.cucumber.junit.Cucumber;
import io.cucumber.junit.CucumberOptions;
import org.junit.runner.RunWith;

@RunWith(Cucumber.class)
@CucumberOptions(
        features = "src/test/resources/features/randomuser",
        glue = {
                "com.qa.automation.stepdefinitions.randomuser",
                "com.qa.automation.stepdefinitions.common",
                "com.qa.automation.hooks"
        },
        plugin = {
                "pretty",
                "html:build/reports/cucumber/randomuser-report.html",
                "json:build/reports/cucumber/randomuser-report.json"
        },
        monochrome = true,
        tags = "@randomuser"
)
public class RandomUserApiTestRunner {
}
