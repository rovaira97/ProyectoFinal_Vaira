package com.proyectofinal.runners;

import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;

@CucumberOptions(
        features = "src/test/resources/features",
        glue = {
                "com.proyectofinal.steps",
                "com.proyectofinal.hooks"
        },
        plugin = {
                "pretty"
        }
)
public class TestRunner extends AbstractTestNGCucumberTests {
}
