/*\n * Copyright 2025. All rights reserved.\n */
import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;

@CucumberOptions(
	features = "src/test/resources/features",
	glue = {"stepdefs"},
	plugin = {"pretty", "io.qameta.allure.cucumber7jvm.AllureCucumber7Jvm"})
public class HybridCucumberRunner extends AbstractTestNGCucumberTests {}
