package co.com.AutomatizacionInternet.tasks;

import co.com.AutomatizacionInternet.models.DatosPrueba;
import co.com.AutomatizacionInternet.userinterfaces.EvaluacionesCreatePage;
import co.com.AutomatizacionInternet.userinterfaces.EvaluacionesPage;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.Tasks;
import net.serenitybdd.screenplay.abilities.BrowseTheWeb;
import net.serenitybdd.screenplay.actions.Click;
import net.serenitybdd.screenplay.actions.Enter;
import net.serenitybdd.screenplay.actions.Scroll;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.time.LocalDate;

public class CrearEvaluacion implements Task {

    public static CrearEvaluacion dePrueba() {
        return Tasks.instrumented(CrearEvaluacion.class);
    }

    @Override
    public <T extends Actor> void performAs(T actor) {
        String titulo = "Eval Auto " + System.currentTimeMillis();
        String fecha = LocalDate.now().toString();
        actor.remember(DatosPrueba.TITULO_EVALUACION, titulo);

        actor.attemptsTo(
                NavegarA.laRuta("evaluaciones/crear"),
                EsperarElemento.seaVisible(EvaluacionesCreatePage.TITULO),
                Enter.theValue(titulo).into(EvaluacionesCreatePage.CAMPO_TITULO),
                Enter.theValue(fecha).into(EvaluacionesCreatePage.CAMPO_FECHA),
                Enter.theValue("10").into(EvaluacionesCreatePage.CAMPO_PORCENTAJE)
        );

        completarSelects(actor);
        enviarFormulario(actor);
        esperarListadoEvaluaciones(actor);

        actor.attemptsTo(
                EsperarElemento.seaVisible(EvaluacionesPage.TITULO),
                EsperarElemento.seaVisible(EvaluacionesPage.filaPorTitulo(titulo))
        );
    }

    private void completarSelects(Actor actor) {
        seleccionarIndice(actor, EvaluacionesCreatePage.SELECT_MATERIA, 1);
        seleccionarIndice(actor, EvaluacionesCreatePage.SELECT_CURSO, 1);
        seleccionarIndice(actor, EvaluacionesCreatePage.SELECT_PROFESOR, 1);
        seleccionarValor(actor, EvaluacionesCreatePage.SELECT_TIPO, "examen");
    }

    private void seleccionarIndice(Actor actor, net.serenitybdd.screenplay.targets.Target selectTarget, int index) {
        Select select = new Select(selectTarget.resolveFor(actor));
        if (select.getOptions().size() > index) {
            select.selectByIndex(index);
        }
    }

    private void seleccionarValor(Actor actor, net.serenitybdd.screenplay.targets.Target selectTarget, String value) {
        Select select = new Select(selectTarget.resolveFor(actor));
        select.selectByValue(value);
    }

    private void enviarFormulario(Actor actor) {
        actor.attemptsTo(
                Scroll.to(EvaluacionesCreatePage.BOTON_GUARDAR),
                Click.on(EvaluacionesCreatePage.BOTON_GUARDAR)
        );
    }

    private void esperarListadoEvaluaciones(Actor actor) {
        WebDriverWait wait = new WebDriverWait(BrowseTheWeb.as(actor).getDriver(), Duration.ofSeconds(20));
        wait.until(driver -> {
            String url = driver.getCurrentUrl();
            return url.contains("evaluaciones") && !url.contains("crear");
        });
    }
}