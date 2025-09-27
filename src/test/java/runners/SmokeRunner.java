package runners;
import org.junit.platform.suite.api.*;
import org.junit.platform.suite.api.ConfigurationParameter;
import org.junit.platform.suite.api.IncludeEngines;
import org.junit.platform.suite.api.SelectClasspathResource;
import org.junit.platform.suite.api.Suite;

import static io.cucumber.junit.platform.engine.Constants.GLUE_PROPERTY_NAME;

@Suite
@IncludeEngines("cucumber")
@SelectClasspathResource("features")
@ConfigurationParameter(key = GLUE_PROPERTY_NAME, value = "steps") // set up right definition of glue
@ConfigurationParameter(key = "cucumber.glue", value = "steps")
@ExcludeTags("IGNORE")
@IncludeTags({"smoke", "api", "regression"}) //-> if we wanna include multiply tags we use curly braces
public class SmokeRunner {

}
