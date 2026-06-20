package co.com.AutomatizacionInternet.tasks;

import co.com.AutomatizacionInternet.models.DatosPrueba;
import co.com.AutomatizacionInternet.userinterfaces.EvaluacionesPage;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.Tasks;
import net.serenitybdd.screenplay.actions.Click;
import net.serenitybdd.screenplay.actions.Switch;

public class EliminarEvaluacion implements Task {

    public static EliminarEvaluacion dePrueba() {
        return Tasks.instrumented(EliminarEvaluacion.class);
    }

    @Override
    public <T extends Actor> void performAs(T actor) {
        String titulo = actor.recall(DatosPrueba.TITULO_EVALUACION);

        actor.attemptsTo(
                EsperarElemento.seaVisible(EvaluacionesPage.TABLA),
                Click.on(EvaluacionesPage.botonEliminarPorTitulo(titulo))
        );
        aceptarConfirmacion(actor);
        actor.attemptsTo(EsperarElemento.seaVisible(EvaluacionesPage.TITULO));
    }

    private void aceptarConfirmacion(Actor actor) {
        try {
            actor.attemptsTo(Switch.toAlert().andAccept());
        } catch (Exception ignored) {
        }
    }
}