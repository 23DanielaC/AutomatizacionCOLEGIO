package co.com.AutomatizacionInternet.tasks;

import co.com.AutomatizacionInternet.models.CredencialesLogin;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.Tasks;

public class IniciarSesionAdmin implements Task {

    public static IniciarSesionAdmin unaSolaVez() {
        return Tasks.instrumented(IniciarSesionAdmin.class);
    }

    @Override
    public <T extends Actor> void performAs(T actor) {
        actor.attemptsTo(
                AbrirPagina.deColegioRosario(),
                Autenticarse.conCredenciales(CredencialesLogin.ADMIN_CORREO, CredencialesLogin.CONTRASENA),
                EsperarDashboard.cargue()
        );
    }
}