package cucumberOptions;

import org.junit.platform.suite.api.ConfigurationParameter;
import org.junit.platform.suite.api.IncludeEngines;
import org.junit.platform.suite.api.SelectClasspathResource;
import org.junit.platform.suite.api.Suite;

import static io.cucumber.junit.platform.engine.Constants.GLUE_PROPERTY_NAME;
import static io.cucumber.junit.platform.engine.Constants.PLUGIN_PROPERTY_NAME;
import static io.cucumber.junit.platform.engine.Constants.FILTER_TAGS_PROPERTY_NAME;


@Suite
@SelectClasspathResource("features") // folder under src/test/resources
@IncludeEngines("cucumber")
@ConfigurationParameter(key = GLUE_PROPERTY_NAME, value = "stepDefinations")
@ConfigurationParameter(key = PLUGIN_PROPERTY_NAME, value = "pretty")
@ConfigurationParameter(key = PLUGIN_PROPERTY_NAME, value = "json:target/jsonReports/cucumber-reports.json")
//@ConfigurationParameter(key = FILTER_TAGS_PROPERTY_NAME, value = "@DeletePlace")

//@RunWith(Cucumber.class)
//@CucumberOptions(features="src/test/resources/features", glue={"stepDefinations"}, tags="@DeletePlace")


public class TestRunner {
	
	
	

}
