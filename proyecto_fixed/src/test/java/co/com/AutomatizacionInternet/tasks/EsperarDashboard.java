package co.com.AutomatizacionInternet.tasks;

import co.com.AutomatizacionInternet.userinterfaces.DashboardPage;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.Tasks;

public class EsperarDashboard implements Task {

    public static EsperarDashboard cargue() {
        return Tasks.instrumented(EsperarDashboard.class);
    }

    @Override
    public <T extends Actor> void performAs(T actor) {
        actor.attemptsTo(EsperarElemento.seaVisible(DashboardPage.MENSAJE_BIENVENIDA));
    }
}