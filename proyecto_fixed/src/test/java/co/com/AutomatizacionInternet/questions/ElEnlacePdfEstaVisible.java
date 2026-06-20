package co.com.AutomatizacionInternet.questions;

import co.com.AutomatizacionInternet.userinterfaces.HorarioPage;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Question;

public class ElEnlacePdfEstaVisible implements Question<Boolean> {

    public static ElEnlacePdfEstaVisible enHorario() {
        return new ElEnlacePdfEstaVisible();
    }

    @Override
    public Boolean answeredBy(Actor actor) {
        try {
            return HorarioPage.BOTON_DESCARGAR_PDF.resolveFor(actor).isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }
}
