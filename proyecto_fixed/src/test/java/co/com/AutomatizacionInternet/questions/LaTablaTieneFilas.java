package co.com.AutomatizacionInternet.questions;

import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Question;
import net.serenitybdd.screenplay.targets.Target;

public class LaTablaTieneFilas implements Question<Boolean> {

    private final Target filas;
    private final int minimo;

    public LaTablaTieneFilas(Target filas, int minimo) {
        this.filas = filas;
        this.minimo = minimo;
    }

    public static LaTablaTieneFilas alMenos(Target filas, int minimo) {
        return new LaTablaTieneFilas(filas, minimo);
    }

    @Override
    public Boolean answeredBy(Actor actor) {
        try {
            return filas.resolveAllFor(actor).size() >= minimo;
        } catch (Exception e) {
            return false;
        }
    }
}
