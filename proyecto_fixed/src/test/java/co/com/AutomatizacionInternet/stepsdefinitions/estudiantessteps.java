package co.com.AutomatizacionInternet.stepsdefinitions;

import co.com.AutomatizacionInternet.questions.LaPaginaMuestraTitulo;
import co.com.AutomatizacionInternet.questions.LaTablaTieneFilas;
import co.com.AutomatizacionInternet.questions.ValidacionElementoVisible;
import co.com.AutomatizacionInternet.tasks.EsperarElemento;
import co.com.AutomatizacionInternet.tasks.NavegarA;
import co.com.AutomatizacionInternet.userinterfaces.EstudiantesPage;
import io.cucumber.java.es.Cuando;
import io.cucumber.java.es.Entonces;

import static net.serenitybdd.screenplay.GivenWhenThen.seeThat;
import static net.serenitybdd.screenplay.actors.OnStage.theActorInTheSpotlight;
import static org.hamcrest.Matchers.is;

public class estudiantessteps {

    @Cuando("^navega al modulo de estudiantes$")
    public void navegar() {
        theActorInTheSpotlight().attemptsTo(
                NavegarA.laRuta("estudiantes"),
                EsperarElemento.seaVisible(EstudiantesPage.TITULO)
        );
    }

    @Entonces("^deberia validar el titulo de la pagina de estudiantes$")
    public void validarTitulo() {
        theActorInTheSpotlight().attemptsTo(EsperarElemento.seaVisible(EstudiantesPage.TITULO));
        theActorInTheSpotlight().should(
                seeThat("titulo pagina estudiantes",
                        LaPaginaMuestraTitulo.conTexto(EstudiantesPage.TITULO, "Gestión de Estudiantes"), is(true))
        );
    }

    @Entonces("^deberia validar que la tabla de estudiantes tiene registros$")
    public void validarTabla() {
        theActorInTheSpotlight().attemptsTo(EsperarElemento.seaVisible(EstudiantesPage.TABLA));
        theActorInTheSpotlight().should(
                seeThat("tabla estudiantes con registros",
                        LaTablaTieneFilas.alMenos(EstudiantesPage.FILAS_TABLA, 1), is(true))
        );
    }

    @Entonces("^deberia validar el boton nuevo estudiante visible$")
    public void validarBotonNuevo() {
        theActorInTheSpotlight().attemptsTo(EsperarElemento.seaVisible(EstudiantesPage.BOTON_NUEVO));
        theActorInTheSpotlight().should(
                seeThat("boton Nuevo visible",
                        ValidacionElementoVisible.de(EstudiantesPage.BOTON_NUEVO, "boton Nuevo estudiante"), is(true))
        );
    }
}
