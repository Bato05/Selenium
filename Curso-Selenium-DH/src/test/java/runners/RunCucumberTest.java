package runners;

import io.cucumber.junit.Cucumber;
import io.cucumber.junit.CucumberOptions;
import org.junit.runner.RunWith;

@RunWith(Cucumber.class)
//determina el enlace con los stepts con el codigo
@CucumberOptions (
            features ="src/test/resources/features",
            glue = "stepts",
            plugin = {"pretty", "html:target/cucumber-reports"}
)

public class RunCucumberTest {
}
