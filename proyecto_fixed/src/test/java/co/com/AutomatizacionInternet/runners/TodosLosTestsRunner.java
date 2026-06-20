package co.com.AutomatizacionInternet.runners;

import io.cucumber.junit.CucumberOptions;
import net.serenitybdd.cucumber.CucumberWithSerenity;
import org.junit.runner.RunWith;

@RunWith(CucumberWithSerenity.class)
@CucumberOptions(
        features = {
                "src/test/resources/features/01_login_negativo.feature",
                "src/test/resources/features/02_login_exitoso.feature",
                "src/test/resources/features/03_admin_dashboard.feature",
                "src/test/resources/features/04_admin_estudiantes.feature",
                "src/test/resources/features/05_admin_cursos.feature",
                "src/test/resources/features/06_admin_inscripciones.feature",
                "src/test/resources/features/07_admin_evaluaciones.feature",
                "src/test/resources/features/08_admin_reportes.feature",
                "src/test/resources/features/09_prof_dashboard.feature",
                "src/test/resources/features/10_prof_estudiantes.feature",
                "src/test/resources/features/11_prof_evaluaciones.feature",
                "src/test/resources/features/12_prof_inscripciones_horario.feature",
                "src/test/resources/features/13_prof_reportes.feature",
                "src/test/resources/features/14_flujo_e2e_admin.feature",
                "src/test/resources/features/15_flujo_e2e_profesor.feature"
        },
        glue = {
                "co.com.AutomatizacionInternet.stepsdefinitions",
                "co.com.AutomatizacionInternet.utils.hooks"
        },
        plugin = {
                "pretty",
                "html:target/cucumber-reports",
                "json:target/cucumber.json"
        },
        snippets = CucumberOptions.SnippetType.CAMELCASE)
public class TodosLosTestsRunner {
}