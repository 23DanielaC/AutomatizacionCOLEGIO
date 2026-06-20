package co.com.AutomatizacionInternet.tasks;

import co.com.AutomatizacionInternet.userinterfaces.HorarioPage;
import co.com.AutomatizacionInternet.userinterfaces.InscripcionesPage;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.Tasks;
import net.serenitybdd.screenplay.actions.Open;
import org.openqa.selenium.support.ui.Select;

public class VerHorarioEstudiante implements Task {

    public static VerHorarioEstudiante desdeInscripciones() {
        return Tasks.instrumented(VerHorarioEstudiante.class);
    }

    @Override
    public <T extends Actor> void performAs(T actor) {
        Select select = new Select(InscripcionesPage.SELECT_ESTUDIANTE.resolveFor(actor));
        String estudianteId = select.getFirstSelectedOption().getAttribute("value");

        actor.attemptsTo(
                EsperarElemento.seaVisible(InscripcionesPage.BOTON_VER_HORARIO),
                Open.url("http://localhost/colegio_rosario/public/inscripciones/horario/" + estudianteId),
                EsperarElemento.seaVisible(HorarioPage.TITULO)
        );
    }
}