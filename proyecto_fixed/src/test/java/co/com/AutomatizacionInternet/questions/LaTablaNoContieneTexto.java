package co.com.AutomatizacionInternet.questions;

import net.serenitybdd.core.pages.WebElementFacade;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Question;
import net.serenitybdd.screenplay.targets.Target;

public class LaTablaNoContieneTexto implements Question<Boolean> {

    private final Target tabla;
    private final String texto;

    public LaTablaNoContieneTexto(Target tabla, String texto) {
        this.tabla = tabla;
        this.texto = texto;
    }

    public static LaTablaNoContieneTexto en(Target tabla, String texto) {
        return new LaTablaNoContieneTexto(tabla, texto);
    }

    @Override
    public Boolean answeredBy(Actor actor) {
        try {
            WebElementFacade element = tabla.resolveFor(actor);
            return !element.isPresent() || !element.getText().contains(texto);
        } catch (Exception e) {
            return true;
        }
    }
}