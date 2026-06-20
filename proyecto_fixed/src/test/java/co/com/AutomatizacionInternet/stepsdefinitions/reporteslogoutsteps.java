package co.com.AutomatizacionInternet.stepsdefinitions;

import co.com.AutomatizacionInternet.questions.LaPaginaMuestraTitulo;
import co.com.AutomatizacionInternet.questions.ValidacionElementoVisible;
import co.com.AutomatizacionInternet.questions.ValidacionSesionCerrada;
import co.com.AutomatizacionInternet.tasks.CerrarSesion;
import co.com.AutomatizacionInternet.tasks.EsperarElemento;
import co.com.AutomatizacionInternet.tasks.EsperarPaginaLogin;
import co.com.AutomatizacionInternet.tasks.NavegarA;
import co.com.AutomatizacionInternet.userinterfaces.ReportesPage;
import io.cucumber.java.es.Cuando;
import io.cucumber.java.es.Entonces;

import static net.serenitybdd.screenplay.GivenWhenThen.seeThat;
import static net.serenitybdd.screenplay.actors.OnStage.theActorInTheSpotlight;
import static org.hamcrest.Matchers.is;

public class reporteslogoutsteps {

    @Cuando("^navega al reporte de notas$")
    public void navegarReporte() {
        theActorInTheSpotlight().attemptsTo(
                NavegarA.laRuta("reportes/notas"),
                EsperarElemento.seaVisible(ReportesPage.TITULO_NOTAS)
        );
    }

    @Cuando("^cierra sesion desde el menu$")
    public void cerrarSesion() {
        theActorInTheSpotlight().attemptsTo(CerrarSesion.delSistema());
    }

    @Entonces("^deberia validar el titulo del reporte de notas$")
    public void validarTituloReporte() {
        theActorInTheSpotlight().attemptsTo(EsperarElemento.seaVisible(ReportesPage.TITULO_NOTAS));
        theActorInTheSpotlight().should(
                seeThat("titulo reporte notas",
                        LaPaginaMuestraTitulo.conTexto(ReportesPage.TITULO_NOTAS, "Reporte de Notas"), is(true))
        );
    }

    @Entonces("^deberia validar el boton descargar CSV del reporte visible$")
    public void validarBotonCsv() {
        theActorInTheSpotlight().attemptsTo(EsperarElemento.seaVisible(ReportesPage.BOTON_DESCARGAR_CSV));
        theActorInTheSpotlight().should(
                seeThat("boton Descargar CSV visible",
                        ValidacionElementoVisible.de(ReportesPage.BOTON_DESCARGAR_CSV, "Descargar CSV reporte"), is(true))
        );
    }

    @Entonces("^deberia validar que regresa al formulario de login$")
    public void validarRegresoLogin() {
        theActorInTheSpotlight().attemptsTo(EsperarPaginaLogin.cargue());
        theActorInTheSpotlight().should(
                seeThat("formulario login tras logout",
                        ValidacionSesionCerrada.elFormularioLoginEstaVisible(), is(true))
        );
    }
}