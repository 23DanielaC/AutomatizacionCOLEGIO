package co.com.AutomatizacionInternet.questions;

import co.com.AutomatizacionInternet.userinterfaces.LoginPage;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Question;

public class ValidacionSesionCerrada implements Question<Boolean> {

    public static ValidacionSesionCerrada elFormularioLoginEstaVisible() {
        return new ValidacionSesionCerrada();
    }

    @Override
    public Boolean answeredBy(Actor actor) {
        try {
            return LoginPage.BOTON_INGRESAR.resolveFor(actor).isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }
}
