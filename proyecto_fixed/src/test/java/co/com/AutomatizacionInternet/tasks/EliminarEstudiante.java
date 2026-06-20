package co.com.AutomatizacionInternet.tasks;

import co.com.AutomatizacionInternet.models.DatosPrueba;
import co.com.AutomatizacionInternet.userinterfaces.EstudiantesPage;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.Tasks;
import net.serenitybdd.screenplay.actions.Click;
import net.serenitybdd.screenplay.actions.Switch;

public class EliminarEstudiante implements Task {

    public static EliminarEstudiante dePrueba() {
        return Tasks.instrumented(EliminarEstudiante.class);
    }

    @Override
    public <T extends Actor> void performAs(T actor) {
        String documento = actor.recall(DatosPrueba.DOCUMENTO_ESTUDIANTE);

        actor.attemptsTo(
                EsperarElemento.seaVisible(EstudiantesPage.filaPorDocumento(documento)),
                Click.on(EstudiantesPage.botonEliminarPorDocumento(documento))
        );
        aceptarConfirmacion(actor);
        actor.attemptsTo(EsperarElemento.seaVisible(EstudiantesPage.TITULO));
    }

    private void aceptarConfirmacion(Actor actor) {
        try {
            actor.attemptsTo(Switch.toAlert().andAccept());
        } catch (Exception ignored) {
        }
    }
}