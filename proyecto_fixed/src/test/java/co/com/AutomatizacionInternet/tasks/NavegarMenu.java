package co.com.AutomatizacionInternet.tasks;

import co.com.AutomatizacionInternet.userinterfaces.LayoutPage;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.Tasks;
import net.serenitybdd.screenplay.actions.Click;
import net.serenitybdd.screenplay.matchers.WebElementStateMatchers;
import net.serenitybdd.screenplay.targets.Target;
import net.serenitybdd.screenplay.waits.WaitUntil;

public class NavegarMenu implements Task {

    private final Target enlace;

    public NavegarMenu(Target enlace) {
        this.enlace = enlace;
    }

    public static NavegarMenu estudiantes() {
        return Tasks.instrumented(NavegarMenu.class, LayoutPage.NAV_ESTUDIANTES);
    }

    public static NavegarMenu evaluaciones() {
        return Tasks.instrumented(NavegarMenu.class, LayoutPage.NAV_EVALUACIONES);
    }

    @Override
    public <T extends Actor> void performAs(T actor) {
        actor.attemptsTo(
                WaitUntil.the(enlace, WebElementStateMatchers.isVisible()).forNoMoreThan(10).seconds(),
                Click.on(enlace),
                WaitUntil.the(enlace, WebElementStateMatchers.isVisible()).forNoMoreThan(10).seconds()
        );
    }
}