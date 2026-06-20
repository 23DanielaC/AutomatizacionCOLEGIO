package co.com.AutomatizacionInternet.stepsdefinitions;

import co.com.AutomatizacionInternet.models.DatosPrueba;
import co.com.AutomatizacionInternet.questions.LaPaginaMuestraTitulo;
import co.com.AutomatizacionInternet.questions.LaTablaContieneTexto;
import co.com.AutomatizacionInternet.questions.LaTablaNoContieneTexto;
import co.com.AutomatizacionInternet.questions.ValidacionElementoVisible;
import co.com.AutomatizacionInternet.tasks.CrearEvaluacion;
import co.com.AutomatizacionInternet.tasks.EliminarEvaluacion;
import co.com.AutomatizacionInternet.tasks.EsperarElemento;
import co.com.AutomatizacionInternet.tasks.NavegarA;
import co.com.AutomatizacionInternet.tasks.NavegarMenu;
import co.com.AutomatizacionInternet.userinterfaces.EvaluacionesPage;
import io.cucumber.java.es.Cuando;
import io.cucumber.java.es.Entonces;

import static net.serenitybdd.screenplay.GivenWhenThen.seeThat;
import static net.serenitybdd.screenplay.actors.OnStage.theActorInTheSpotlight;
import static org.hamcrest.Matchers.is;

public class evaluacionessteps {

    @Cuando("^navega al modulo de evaluaciones$")
    public void navegar() {
        theActorInTheSpotlight().attemptsTo(
                NavegarMenu.evaluaciones(),
                EsperarElemento.seaVisible(EvaluacionesPage.TITULO)
        );
    }

    @Cuando("^el profesor navega al modulo de evaluaciones$")
    public void navegarProfesor() {
        theActorInTheSpotlight().attemptsTo(
                NavegarA.laRuta("evaluaciones"),
                EsperarElemento.seaVisible(EvaluacionesPage.TITULO)
        );
    }

    @Entonces("^deberia validar el titulo de la pagina de evaluaciones$")
    public void validarTitulo() {
        theActorInTheSpotlight().attemptsTo(EsperarElemento.seaVisible(EvaluacionesPage.TITULO));
        theActorInTheSpotlight().should(
                seeThat("titulo evaluaciones",
                        LaPaginaMuestraTitulo.conTexto(EvaluacionesPage.TITULO, "Evaluaciones"), is(true))
        );
    }

    @Entonces("^deberia validar el boton exportar CSV de evaluaciones visible$")
    public void validarExportarCsv() {
        theActorInTheSpotlight().attemptsTo(EsperarElemento.seaVisible(EvaluacionesPage.BOTON_EXPORTAR_CSV));
        theActorInTheSpotlight().should(
                seeThat("boton Exportar CSV visible",
                        ValidacionElementoVisible.de(EvaluacionesPage.BOTON_EXPORTAR_CSV, "Exportar CSV evaluaciones"), is(true))
        );
    }

    @Cuando("^el profesor crea una nueva evaluacion de prueba$")
    public void crearEvaluacion() {
        theActorInTheSpotlight().attemptsTo(CrearEvaluacion.dePrueba());
    }

    @Entonces("^deberia validar que la evaluacion aparece en la tabla$")
    public void validarEvaluacionEnTabla() {
        String titulo = theActorInTheSpotlight().recall(DatosPrueba.TITULO_EVALUACION);
        theActorInTheSpotlight().attemptsTo(EsperarElemento.seaVisible(EvaluacionesPage.filaPorTitulo(titulo)));
        theActorInTheSpotlight().should(
                seeThat("evaluacion creada visible",
                        LaTablaContieneTexto.en(EvaluacionesPage.TABLA, titulo), is(true))
        );
    }

    @Cuando("^el profesor elimina la evaluacion de prueba$")
    public void eliminarEvaluacion() {
        theActorInTheSpotlight().attemptsTo(EliminarEvaluacion.dePrueba());
    }

    @Entonces("^deberia validar que la evaluacion ya no aparece en la tabla$")
    public void validarEvaluacionEliminada() {
        String titulo = theActorInTheSpotlight().recall(DatosPrueba.TITULO_EVALUACION);
        theActorInTheSpotlight().attemptsTo(EsperarElemento.seaVisible(EvaluacionesPage.TITULO));
        theActorInTheSpotlight().should(
                seeThat("evaluacion eliminada",
                        LaTablaNoContieneTexto.en(EvaluacionesPage.TABLA, titulo), is(true))
        );
    }
}