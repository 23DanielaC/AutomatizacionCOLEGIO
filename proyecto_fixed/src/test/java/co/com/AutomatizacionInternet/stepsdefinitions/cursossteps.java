package co.com.AutomatizacionInternet.stepsdefinitions;

import co.com.AutomatizacionInternet.questions.LaPaginaMuestraTitulo;
import co.com.AutomatizacionInternet.questions.LaTablaTieneFilas;
import co.com.AutomatizacionInternet.questions.ValidacionElementoVisible;
import co.com.AutomatizacionInternet.tasks.EsperarElemento;
import co.com.AutomatizacionInternet.tasks.NavegarA;
import co.com.AutomatizacionInternet.userinterfaces.CursosPage;
import io.cucumber.java.es.Cuando;
import io.cucumber.java.es.Entonces;

import static net.serenitybdd.screenplay.GivenWhenThen.seeThat;
import static net.serenitybdd.screenplay.actors.OnStage.theActorInTheSpotlight;
import static org.hamcrest.Matchers.is;

public class cursossteps {

    @Cuando("^navega al modulo de cursos$")
    public void navegar() {
        theActorInTheSpotlight().attemptsTo(NavegarA.laRuta("cursos"));
    }

    @Entonces("^deberia validar el titulo de la pagina de cursos$")
    public void validarTitulo() {
        theActorInTheSpotlight().attemptsTo(EsperarElemento.seaVisible(CursosPage.TITULO));
        theActorInTheSpotlight().should(
                seeThat("titulo pagina cursos",
                        LaPaginaMuestraTitulo.conTexto(CursosPage.TITULO, "Cursos"), is(true))
        );
    }

    @Entonces("^deberia validar que la tabla de cursos tiene registros$")
    public void validarTabla() {
        theActorInTheSpotlight().attemptsTo(EsperarElemento.seaVisible(CursosPage.TABLA));
        theActorInTheSpotlight().should(
                seeThat("tabla cursos con registros",
                        LaTablaTieneFilas.alMenos(CursosPage.FILAS_TABLA, 1), is(true))
        );
    }

    @Entonces("^deberia validar el boton agregar curso visible$")
    public void validarBotonAgregar() {
        theActorInTheSpotlight().attemptsTo(EsperarElemento.seaVisible(CursosPage.BOTON_AGREGAR));
        theActorInTheSpotlight().should(
                seeThat("boton Agregar Curso visible",
                        ValidacionElementoVisible.de(CursosPage.BOTON_AGREGAR, "boton Agregar Curso"), is(true))
        );
    }
}