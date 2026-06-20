package co.com.AutomatizacionInternet.tasks;

import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.Tasks;
import net.serenitybdd.screenplay.actions.Switch;

public class LimpiarPantalla implements Task {

    public static LimpiarPantalla paraContinuar() {
        return Tasks.instrumented(LimpiarPantalla.class);
    }

    @Override
    public <T extends Actor> void performAs(T actor) {
        dismissAlerts(actor);
    }

    private void dismissAlerts(Actor actor) {
        for (int i = 0; i < 2; i++) {
            try {
                actor.attemptsTo(Switch.toAlert().andAccept());
            } catch (Exception e) {
                break;
            }
        }
    }
}