package co.com.AutomatizacionInternet.tasks;

import co.com.AutomatizacionInternet.userinterfaces.LoginPage;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.Tasks;
import net.serenitybdd.screenplay.actions.Clear;
import net.serenitybdd.screenplay.actions.Click;
import net.serenitybdd.screenplay.actions.Enter;
import net.serenitybdd.screenplay.matchers.WebElementStateMatchers;
import net.serenitybdd.screenplay.waits.WaitUntil;

public class Autenticarse implements Task {

    private final String correo;
    private final String contrasena;

    public Autenticarse(String correo, String contrasena) {
        this.correo = correo;
        this.contrasena = contrasena;
    }

    public static Autenticarse conCredenciales(String correo, String contrasena) {
        return Tasks.instrumented(Autenticarse.class, correo, contrasena);
    }

    @Override
    public <T extends Actor> void performAs(T actor) {
        actor.attemptsTo(
                WaitUntil.the(LoginPage.CAMPO_CORREO, WebElementStateMatchers.isVisible())
                        .forNoMoreThan(12).seconds()
        );

        if (correo != null && !correo.isEmpty()) {
            actor.attemptsTo(
                    Clear.field(LoginPage.CAMPO_CORREO),
                    Enter.theValue(correo).into(LoginPage.CAMPO_CORREO)
            );
        } else {
            actor.attemptsTo(Clear.field(LoginPage.CAMPO_CORREO));
        }

        if (contrasena != null && !contrasena.isEmpty()) {
            actor.attemptsTo(
                    Clear.field(LoginPage.CAMPO_CONTRASENA),
                    Enter.theValue(contrasena).into(LoginPage.CAMPO_CONTRASENA)
            );
        } else {
            actor.attemptsTo(Clear.field(LoginPage.CAMPO_CONTRASENA));
        }

        actor.attemptsTo(Click.on(LoginPage.BOTON_INGRESAR));
    }
}
