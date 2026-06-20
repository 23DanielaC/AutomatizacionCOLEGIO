package co.com.AutomatizacionInternet.tasks;

import co.com.AutomatizacionInternet.models.DatosPrueba;
import co.com.AutomatizacionInternet.userinterfaces.EstudiantesCreatePage;
import co.com.AutomatizacionInternet.userinterfaces.EstudiantesPage;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.Tasks;
import net.serenitybdd.screenplay.actions.Click;
import net.serenitybdd.screenplay.actions.Enter;

public class RegistrarEstudiante implements Task {

    public static RegistrarEstudiante dePrueba() {
        return Tasks.instrumented(RegistrarEstudiante.class);
    }

    @Override
    public <T extends Actor> void performAs(T actor) {
        String documento = "AUTO" + System.currentTimeMillis();
        String nombre = "Estudiante Auto " + documento.substring(documento.length() - 6);

        actor.remember(DatosPrueba.DOCUMENTO_ESTUDIANTE, documento);
        actor.remember(DatosPrueba.NOMBRE_ESTUDIANTE, nombre);

        actor.attemptsTo(
                Click.on(EstudiantesPage.BOTON_NUEVO),
                EsperarElemento.seaVisible(EstudiantesCreatePage.TITULO),
                Enter.theValue(nombre).into(EstudiantesCreatePage.CAMPO_NOMBRE),
                Enter.theValue(documento).into(EstudiantesCreatePage.CAMPO_DOCUMENTO),
                Enter.theValue(documento + "@test.rosario.edu.co").into(EstudiantesCreatePage.CAMPO_CORREO),
                Enter.theValue("3001234567").into(EstudiantesCreatePage.CAMPO_TELEFONO),
                Click.on(EstudiantesCreatePage.BOTON_GUARDAR),
                EsperarElemento.seaVisible(EstudiantesPage.TITULO)
        );
    }
}