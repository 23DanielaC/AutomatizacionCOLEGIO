package co.com.AutomatizacionInternet.tasks;

import co.com.AutomatizacionInternet.userinterfaces.LoginPage;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.Tasks;
import net.serenitybdd.screenplay.actions.Open;

public class AbrirPagina implements Task {

    public static AbrirPagina deColegioRosario() {
        return Tasks.instrumented(AbrirPagina.class);
    }

    @Override
    public <T extends Actor> void performAs(T actor) {
        actor.attemptsTo(
                Open.browserOn(new LoginPage()),
                EsperarPaginaLogin.cargue()
        );
    }
}