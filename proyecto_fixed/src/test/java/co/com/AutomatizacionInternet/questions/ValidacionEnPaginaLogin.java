package co.com.AutomatizacionInternet.questions;

import co.com.AutomatizacionInternet.userinterfaces.LoginPage;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Question;
import net.serenitybdd.screenplay.abilities.BrowseTheWeb;

public class ValidacionEnPaginaLogin implements Question<Boolean> {

    public static ValidacionEnPaginaLogin sigueEnLogin() {
        return new ValidacionEnPaginaLogin();
    }

    @Override
    public Boolean answeredBy(Actor actor) {
        try {
            String url = BrowseTheWeb.as(actor).getDriver().getCurrentUrl();
            boolean enLogin = url.contains("login") || url.endsWith("/public/") || url.endsWith("/public");
            boolean formularioVisible = LoginPage.BOTON_INGRESAR.resolveFor(actor).isDisplayed();
            return enLogin && formularioVisible;
        } catch (Exception e) {
            return false;
        }
    }
}
