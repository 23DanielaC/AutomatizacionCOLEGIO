package co.com.AutomatizacionInternet.tasks;

import co.com.AutomatizacionInternet.userinterfaces.LoginPage;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.Tasks;

public class EsperarPaginaLogin implements Task {

    public static EsperarPaginaLogin cargue() {
        return Tasks.instrumented(EsperarPaginaLogin.class);
    }

    @Override
    public <T extends Actor> void performAs(T actor) {
        actor.attemptsTo(
                EsperarElemento.seaVisible(LoginPage.TITULO_LOGIN),
                EsperarElemento.seaVisible(LoginPage.BOTON_INGRESAR)
        );
    }
}