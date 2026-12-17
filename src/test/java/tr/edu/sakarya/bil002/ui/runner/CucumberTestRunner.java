package tr.edu.sakarya.bil002.ui.runner;

import static io.cucumber.junit.platform.engine.Constants.GLUE_PROPERTY_NAME;
import static io.cucumber.junit.platform.engine.Constants.PLUGIN_PROPERTY_NAME;

import org.junit.platform.suite.api.ConfigurationParameter;
import org.junit.platform.suite.api.IncludeEngines;
import org.junit.platform.suite.api.SelectClasspathResource;
import org.junit.platform.suite.api.Suite;

/**
 * Cucumber koşucusu: src/test/resources/features altındaki tüm .feature dosyalarını JUnit 5 ile çalıştırır.
 * HTML raporu: target/cucumber-raporu.html
 */
@Suite
@IncludeEngines("cucumber")
@SelectClasspathResource("features")
@ConfigurationParameter(key = GLUE_PROPERTY_NAME, value = "tr.edu.sakarya.bil002.ui.stepdefs")
@ConfigurationParameter(key = PLUGIN_PROPERTY_NAME,
        value = "pretty, html:target/cucumber-raporu.html, json:target/cucumber-raporu.json")
public class CucumberTestRunner {
}
