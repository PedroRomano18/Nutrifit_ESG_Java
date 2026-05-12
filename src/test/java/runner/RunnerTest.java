package runner;

import io.cucumber.junit.Cucumber;
import io.cucumber.junit.CucumberOptions;
import org.junit.runner.RunWith;

/**
 * Runner principal que executa todos os cenários BDD do projeto NutriFit ESG.
 * Execute com: mvn test
 */
@RunWith(Cucumber.class)
@CucumberOptions(features = "src/test/resources/features", glue = { "steps" }, plugin = {
                "pretty",
                "html:target/cucumber-reports/cucumber.html",
                "json:target/cucumber-reports/cucumber.json"
}, monochrome = true)
public class RunnerTest {
        // Classe de entrada para execução dos testes via JUnit + Cucumber
}
