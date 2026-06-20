package co.com.AutomatizacionInternet.stepsdefinitions;

import co.com.AutomatizacionInternet.questions.ValidacionEnPaginaLogin;
import co.com.AutomatizacionInternet.questions.ValidacionErrorLogin;
import co.com.AutomatizacionInternet.questions.ValidacionLogin;
import co.com.AutomatizacionInternet.questions.ValidacionSesionCerrada;
import co.com.AutomatizacionInternet.tasks.Autenticarse;
import co.com.AutomatizacionInternet.tasks.CerrarSesion;
import co.com.AutomatizacionInternet.tasks.EsperarDashboard;
import co.com.AutomatizacionInternet.tasks.EsperarMensajeError;
import co.com.AutomatizacionInternet.tasks.EsperarPaginaLogin;
import io.cucumber.java.es.Cuando;
import io.cucumber.java.es.Entonces;
import io.cucumber.java.es.Y;

import static net.serenitybdd.screenplay.GivenWhenThen.seeThat;
import static net.serenitybdd.screenplay.actors.OnStage.theActorInTheSpotlight;
import static org.hamcrest.Matchers.is;

public class loginsteps {

    @Cuando("^se autentica con el correo \"([^\"]*)\" y la contrasena \"([^\"]*)\"$")
    public void autenticarse(String correo, String contrasena) {
        theActorInTheSpotlight().attemptsTo(Autenticarse.conCredenciales(correo, contrasena));
    }

    @Y("^cierra la sesion$")
    public void cerrarSesion() {
        theActorInTheSpotlight().attemptsTo(CerrarSesion.delSistema());
    }

    @Entonces("^deberia validar el mensaje de bienvenida \"([^\"]*)\" en el dashboard$")
    public void validarBienvenida(String mensaje) {
        theActorInTheSpotlight().attemptsTo(EsperarDashboard.cargue());
        theActorInTheSpotlight().should(
                seeThat("mensaje de bienvenida en dashboard",
                        ValidacionLogin.elMensajeBienvenidaContiene(mensaje), is(true))
        );
    }

    @Entonces("^deberia validar el mensaje de error \"([^\"]*)\" en el login$")
    public void validarError(String mensaje) {
        theActorInTheSpotlight().attemptsTo(EsperarMensajeError.enLogin());
        theActorInTheSpotlight().should(
                seeThat("mensaje de error en login",
                        ValidacionErrorLogin.elMensajeContiene(mensaje), is(true))
        );
    }

    @Entonces("^deberia validar el resultado de login \"([^\"]*)\"$")
    public void validarResultadoLogin(String resultado) {
        if ("permanece en login".equalsIgnoreCase(resultado)) {
            validarPermaneceLogin();
        } else {
            validarError(resultado);
        }
    }

    @Entonces("^deberia validar que permanece en la pagina de login$")
    public void validarPermaneceLogin() {
        theActorInTheSpotlight().attemptsTo(EsperarPaginaLogin.cargue());
        theActorInTheSpotlight().should(
                seeThat("permanece en login",
                        ValidacionEnPaginaLogin.sigueEnLogin(), is(true))
        );
    }

    @Entonces("^deberia validar que el formulario de login esta visible$")
    public void validarFormularioLogin() {
        theActorInTheSpotlight().attemptsTo(EsperarPaginaLogin.cargue());
        theActorInTheSpotlight().should(
                seeThat("formulario de login visible",
                        ValidacionSesionCerrada.elFormularioLoginEstaVisible(), is(true))
        );
    }
}