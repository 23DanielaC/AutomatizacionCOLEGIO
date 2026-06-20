package co.com.AutomatizacionInternet.stepsdefinitions;

import co.com.AutomatizacionInternet.questions.LaPaginaMuestraTitulo;
import co.com.AutomatizacionInternet.questions.ValidacionElementoVisible;
import co.com.AutomatizacionInternet.tasks.EsperarElemento;
import co.com.AutomatizacionInternet.tasks.NavegarA;
import co.com.AutomatizacionInternet.userinterfaces.InscripcionesPage;
import io.cucumber.java.es.Cuando;
import io.cucumber.java.es.Entonces;

import static net.serenitybdd.screenplay.GivenWhenThen.seeThat;
import static net.serenitybdd.screenplay.actors.OnStage.theActorInTheSpotlight;
import static org.hamcrest.Matchers.is;

public class inscripcionessteps {

    @Cuando("^navega al modulo de inscripciones$")
    public void navegar() {
        theActorInTheSpotlight().attemptsTo(
                NavegarA.laRuta("inscripciones"),
                EsperarElemento.seaVisible(InscripcionesPage.TITULO)
        );
    }

    @Entonces("^deberia validar el titulo de la pagina de inscripciones$")
    public void validarTitulo() {
        theActorInTheSpotlight().attemptsTo(EsperarElemento.seaVisible(InscripcionesPage.TITULO));
        theActorInTheSpotlight().should(
                seeThat("titulo pagina inscripciones",
                        LaPaginaMuestraTitulo.conTexto(InscripcionesPage.TITULO, "Gestión de Inscripciones"), is(true))
        );
    }

    @Entonces("^deberia validar el selector de estudiante visible$")
    public void validarSelector() {
        theActorInTheSpotlight().attemptsTo(EsperarElemento.seaVisible(InscripcionesPage.SELECT_ESTUDIANTE));
        theActorInTheSpotlight().should(
                seeThat("selector estudiante visible",
                        ValidacionElementoVisible.de(InscripcionesPage.SELECT_ESTUDIANTE, "selector estudiante"), is(true))
        );
    }

    @Entonces("^deberia validar el boton ver horario visible$")
    public void validarBotonHorario() {
        theActorInTheSpotlight().attemptsTo(EsperarElemento.seaVisible(InscripcionesPage.BOTON_VER_HORARIO));
        theActorInTheSpotlight().should(
                seeThat("boton Ver Horario visible",
                        ValidacionElementoVisible.de(InscripcionesPage.BOTON_VER_HORARIO, "boton Ver Horario"), is(true))
        );
    }
}