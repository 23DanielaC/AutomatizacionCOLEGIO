package co.com.AutomatizacionInternet.stepsdefinitions;

import co.com.AutomatizacionInternet.questions.ValidacionElementoVisible;
import co.com.AutomatizacionInternet.questions.ValidacionLogin;
import co.com.AutomatizacionInternet.tasks.EsperarDashboard;
import co.com.AutomatizacionInternet.tasks.EsperarElemento;
import co.com.AutomatizacionInternet.userinterfaces.DashboardPage;
import io.cucumber.java.es.Cuando;
import io.cucumber.java.es.Entonces;

import static net.serenitybdd.screenplay.GivenWhenThen.seeThat;
import static net.serenitybdd.screenplay.actors.OnStage.theActorInTheSpotlight;
import static org.hamcrest.Matchers.is;

public class dashboardsteps {

    @Cuando("^visualiza el panel principal$")
    public void verPanel() {
        theActorInTheSpotlight().attemptsTo(EsperarDashboard.cargue());
    }

    @Entonces("^deberia validar las tarjetas de acceso del administrador$")
    public void validarTarjetasAdmin() {
        theActorInTheSpotlight().attemptsTo(
                EsperarElemento.seaVisible(DashboardPage.ENLACE_ESTUDIANTES),
                EsperarElemento.seaVisible(DashboardPage.ENLACE_CURSOS)
        );
        theActorInTheSpotlight().should(
                seeThat("tarjeta Estudiantes visible",
                        ValidacionElementoVisible.de(DashboardPage.ENLACE_ESTUDIANTES, "tarjeta Estudiantes"), is(true)),
                seeThat("tarjeta Cursos visible",
                        ValidacionElementoVisible.de(DashboardPage.ENLACE_CURSOS, "tarjeta Cursos"), is(true))
        );
    }

    @Entonces("^deberia validar la seccion Mis Cursos del profesor$")
    public void validarMisCursos() {
        theActorInTheSpotlight().attemptsTo(EsperarElemento.seaVisible(DashboardPage.TARJETA_MIS_CURSOS));
        theActorInTheSpotlight().should(
                seeThat("seccion Mis Cursos visible",
                        ValidacionElementoVisible.de(DashboardPage.TARJETA_MIS_CURSOS, "Mis Cursos"), is(true))
        );
    }

    @Entonces("^deberia validar su nombre \"([^\"]*)\" en el mensaje de bienvenida$")
    public void validarNombre(String nombre) {
        theActorInTheSpotlight().attemptsTo(EsperarDashboard.cargue());
        theActorInTheSpotlight().should(
                seeThat("nombre en bienvenida",
                        ValidacionLogin.elMensajeBienvenidaContiene(nombre), is(true))
        );
    }
}