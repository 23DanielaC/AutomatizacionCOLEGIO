package co.com.AutomatizacionInternet.tasks;

import co.com.AutomatizacionInternet.models.CredencialesLogin;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.Tasks;

public class IniciarSesionProfesor implements Task {

    public static IniciarSesionProfesor unaSolaVez() {
        return Tasks.instrumented(IniciarSesionProfesor.class);
    }

    @Override
    public <T extends Actor> void performAs(T actor) {
        actor.attemptsTo(
                AbrirPagina.deColegioRosario(),
                Autenticarse.conCredenciales(CredencialesLogin.PROFESOR_CARLOS, CredencialesLogin.CONTRASENA),
                EsperarDashboard.cargue()
        );
    }
}