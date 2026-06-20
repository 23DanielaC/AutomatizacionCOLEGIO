package co.com.AutomatizacionInternet.stepsdefinitions;

import co.com.AutomatizacionInternet.tasks.AbrirPagina;
import co.com.AutomatizacionInternet.tasks.IniciarSesionAdmin;
import co.com.AutomatizacionInternet.tasks.IniciarSesionProfesor;
import io.cucumber.java.es.Dado;

import static net.serenitybdd.screenplay.actors.OnStage.theActorInTheSpotlight;

public class comunsteps {

    @Dado("^que el usuario abre la pagina de login del Colegio Rosario$")
    public void abrirLogin() {
        theActorInTheSpotlight().wasAbleTo(AbrirPagina.deColegioRosario());
    }

    @Dado("^que el administrador ingresa una sola vez al sistema$")
    public void adminIngresaUnaVez() {
        theActorInTheSpotlight().wasAbleTo(IniciarSesionAdmin.unaSolaVez());
    }

    @Dado("^que el profesor ingresa una sola vez al sistema$")
    public void profesorIngresaUnaVez() {
        theActorInTheSpotlight().wasAbleTo(IniciarSesionProfesor.unaSolaVez());
    }
}