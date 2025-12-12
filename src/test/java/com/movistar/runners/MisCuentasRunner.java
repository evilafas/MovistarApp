package com.movistar.runners;

import cucumber.api.CucumberOptions;
import cucumber.api.SnippetType;
import net.serenitybdd.cucumber.CucumberWithSerenity;
import org.junit.runner.RunWith;

@RunWith(CucumberWithSerenity.class)
@CucumberOptions(features =
        "src/test/resources/features/Acceso_Cuentas.feature",
        glue = "com/movistar/stepDefinitions",
        snippets = SnippetType.CAMELCASE
)
public class MisCuentasRunner {
}
