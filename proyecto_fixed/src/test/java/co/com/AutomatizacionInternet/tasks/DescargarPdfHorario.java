package co.com.AutomatizacionInternet.tasks;

import co.com.AutomatizacionInternet.userinterfaces.HorarioPage;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.Tasks;
import net.serenitybdd.screenplay.actions.Click;
import net.serenitybdd.screenplay.matchers.WebElementStateMatchers;
import net.serenitybdd.screenplay.waits.WaitUntil;

public class DescargarPdfHorario implements Task {

    public static DescargarPdfHorario delEstudiante() {
        return Tasks.instrumented(DescargarPdfHorario.class);
    }

    @Override
    public <T extends Actor> void performAs(T actor) {
        actor.attemptsTo(
                WaitUntil.the(HorarioPage.BOTON_DESCARGAR_PDF, WebElementStateMatchers.isVisible())
                        .forNoMoreThan(8).seconds(),
                Click.on(HorarioPage.BOTON_DESCARGAR_PDF)
        );
    }
}
