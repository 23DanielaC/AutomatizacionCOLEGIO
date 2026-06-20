package co.com.AutomatizacionInternet.tasks;

import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.Tasks;
import net.serenitybdd.screenplay.abilities.BrowseTheWeb;
import net.serenitybdd.screenplay.actions.Open;
import net.serenitybdd.screenplay.matchers.WebElementStateMatchers;
import net.serenitybdd.screenplay.waits.WaitUntil;
import org.openqa.selenium.By;

public class NavegarA implements Task {

    private static final String BASE = "http://localhost/colegio_rosario/public/";
    private final String ruta;

    public NavegarA(String ruta) {
        this.ruta = ruta;
    }

    public static NavegarA laRuta(String ruta) {
        return Tasks.instrumented(NavegarA.class, ruta);
    }

    @Override
    public <T extends Actor> void performAs(T actor) {
        actor.attemptsTo(Open.url(BASE + ruta));
        actor.attemptsTo(
                WaitUntil.the(By.tagName("body"), WebElementStateMatchers.isVisible())
                        .forNoMoreThan(12).seconds()
        );
    }
}