package co.com.AutomatizacionInternet.utils.hooks;

import io.cucumber.java.After;
import io.cucumber.java.Before;
import io.github.bonigarcia.wdm.WebDriverManager;
import net.serenitybdd.screenplay.actors.OnlineCast;

import static net.serenitybdd.screenplay.actors.OnStage.drawTheCurtain;
import static net.serenitybdd.screenplay.actors.OnStage.setTheStage;
import static net.serenitybdd.screenplay.actors.OnStage.theActorCalled;

public class PreparacionEscenario {

    private static volatile boolean driverReady = false;

    @Before(order = 0)
    public void prepararEscenario() {
        if (!driverReady) {
            WebDriverManager.chromedriver().setup();
            driverReady = true;
        }
        setTheStage(new OnlineCast());
        theActorCalled("usuario");
    }

    @After(order = 0)
    public void cerrarSesionNavegador() {
        drawTheCurtain();
    }
}