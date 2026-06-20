package co.com.AutomatizacionInternet.stepsdefinitions;

import co.com.AutomatizacionInternet.questions.ElEnlacePdfEstaVisible;
import co.com.AutomatizacionInternet.questions.LaPaginaMuestraTitulo;
import co.com.AutomatizacionInternet.questions.ValidacionElementoVisible;
import co.com.AutomatizacionInternet.tasks.DescargarPdfHorario;
import co.com.AutomatizacionInternet.tasks.EsperarElemento;
import co.com.AutomatizacionInternet.tasks.VerHorarioEstudiante;
import co.com.AutomatizacionInternet.userinterfaces.HorarioPage;
import io.cucumber.java.es.Cuando;
import io.cucumber.java.es.Entonces;
import io.cucumber.java.es.Y;

import static net.serenitybdd.screenplay.GivenWhenThen.seeThat;
import static net.serenitybdd.screenplay.actors.OnStage.theActorInTheSpotlight;
import static org.hamcrest.Matchers.is;

public class horariosteps {

    @Cuando("^consulta el horario del estudiante$")
    public void consultarHorario() {
        theActorInTheSpotlight().attemptsTo(VerHorarioEstudiante.desdeInscripciones());
    }

    @Y("^descarga el PDF del horario$")
    public void descargarPdf() {
        theActorInTheSpotlight().attemptsTo(DescargarPdfHorario.delEstudiante());
    }

    @Entonces("^deberia validar el titulo del horario del estudiante$")
    public void validarTitulo() {
        theActorInTheSpotlight().attemptsTo(EsperarElemento.seaVisible(HorarioPage.TITULO));
        theActorInTheSpotlight().should(
                seeThat("titulo horario",
                        LaPaginaMuestraTitulo.conTexto(HorarioPage.TITULO, "Horario del Estudiante"), is(true))
        );
    }

    @Entonces("^deberia validar el enlace descargar PDF visible$")
    public void validarEnlacePdf() {
        theActorInTheSpotlight().attemptsTo(EsperarElemento.seaVisible(HorarioPage.BOTON_DESCARGAR_PDF));
        theActorInTheSpotlight().should(
                seeThat("enlace PDF visible",
                        ElEnlacePdfEstaVisible.enHorario(), is(true))
        );
    }

    @Entonces("^deberia validar la tabla del horario visible$")
    public void validarTablaHorario() {
        theActorInTheSpotlight().attemptsTo(EsperarElemento.seaVisible(HorarioPage.TABLA_HORARIO));
        theActorInTheSpotlight().should(
                seeThat("tabla horario visible",
                        ValidacionElementoVisible.de(HorarioPage.TABLA_HORARIO, "tabla horario"), is(true))
        );
    }
}