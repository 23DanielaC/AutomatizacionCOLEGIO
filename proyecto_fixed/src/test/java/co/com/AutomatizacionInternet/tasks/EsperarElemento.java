package co.com.AutomatizacionInternet.tasks;

import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.Tasks;
import net.serenitybdd.screenplay.matchers.WebElementStateMatchers;
import net.serenitybdd.screenplay.targets.Target;
import net.serenitybdd.screenplay.waits.WaitUntil;

public class EsperarElemento implements Task {

    private final Target elemento;
    private final int segundos;

    public EsperarElemento(Target elemento, int segundos) {
        this.elemento = elemento;
        this.segundos = segundos;
    }

    public static EsperarElemento seaVisible(Target elemento) {
        return Tasks.instrumented(EsperarElemento.class, elemento, 12);
    }

    @Override
    public <T extends Actor> void performAs(T actor) {
        actor.attemptsTo(
                WaitUntil.the(elemento, WebElementStateMatchers.isVisible())
                        .forNoMoreThan(segundos).seconds()
        );
    }
}