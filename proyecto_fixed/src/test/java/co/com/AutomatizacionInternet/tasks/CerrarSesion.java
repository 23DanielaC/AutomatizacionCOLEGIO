package co.com.AutomatizacionInternet.tasks;

import co.com.AutomatizacionInternet.userinterfaces.LayoutPage;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.Tasks;
import net.serenitybdd.screenplay.abilities.BrowseTheWeb;
import net.serenitybdd.screenplay.actions.Click;
import net.serenitybdd.screenplay.actions.Open;
import net.serenitybdd.screenplay.matchers.WebElementStateMatchers;
import net.serenitybdd.screenplay.waits.WaitUntil;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class CerrarSesion implements Task {

    private static final String LOGIN_URL = "http://localhost/colegio_rosario/public/login";

    public static CerrarSesion delSistema() {
        return Tasks.instrumented(CerrarSesion.class);
    }

    @Override
    public <T extends Actor> void performAs(T actor) {
        try {
            if (LayoutPage.BOTON_CERRAR_SESION.resolveFor(actor).isDisplayed()) {
                actor.attemptsTo(
                        WaitUntil.the(LayoutPage.BOTON_CERRAR_SESION, WebElementStateMatchers.isVisible())
                                .forNoMoreThan(8).seconds(),
                        Click.on(LayoutPage.BOTON_CERRAR_SESION)
                );
            } else {
                actor.attemptsTo(Open.url("http://localhost/colegio_rosario/public/logout"));
            }
        } catch (Exception e) {
            actor.attemptsTo(Open.url("http://localhost/colegio_rosario/public/logout"));
        }

        esperarLogin(actor);
        actor.attemptsTo(EsperarPaginaLogin.cargue());
    }

    private void esperarLogin(Actor actor) {
        try {
            WebDriverWait wait = new WebDriverWait(BrowseTheWeb.as(actor).getDriver(), Duration.ofSeconds(12));
            wait.until(ExpectedConditions.urlContains("login"));
        } catch (Exception e) {
            actor.attemptsTo(Open.url(LOGIN_URL));
        }
    }
}
