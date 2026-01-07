package shopin.runner;


import io.cucumber.junit.Cucumber;
import io.cucumber.junit.CucumberOptions;
import org.junit.runner.RunWith;

@RunWith(Cucumber.class)

@CucumberOptions(

        features = "src/test/resources/buy.feature",
        glue = "shopin.stepDefinitions",

        plugin = {"pretty", "html:target/shopin-report.html"}

)

public class Runner {
}
