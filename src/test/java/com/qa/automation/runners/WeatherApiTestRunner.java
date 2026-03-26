package com.qa.automation.runners;

import io.cucumber.junit.Cucumber;
import io.cucumber.junit.CucumberOptions;
import org.junit.runner.RunWith;

@RunWith(Cucumber.class)
@CucumberOptions(
        features = "src/test/resources/features/weather",
        glue = {
                "com.qa.automation.stepdefinitions.weather",
                "com.qa.automation.stepdefinitions.common",
                "com.qa.automation.hooks"
        },
        plugin = {
                "pretty",
                "html:build/reports/cucumber/weather-report.html",
                "json:build/reports/cucumber/weather-report.json"
        },
        monochrome = true,
        tags = "@weather"
)
public class WeatherApiTestRunner {
}
