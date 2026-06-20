package co.com.AutomatizacionInternet.questions;

import co.com.AutomatizacionInternet.userinterfaces.DashboardPage;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Question;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class ValidacionSesionActiva implements Question<Boolean> {

    private static final Logger logger = LoggerFactory.getLogger(ValidacionSesionActiva.class);

    public static ValidacionSesionActiva enDashboard() {
        return new ValidacionSesionActiva();
    }

    @Override
    public Boolean answeredBy(Actor actor) {
        try {
            boolean activa = DashboardPage.MENSAJE_BIENVENIDA.resolveFor(actor).isDisplayed();
            logger.info("Validacion sesion activa en dashboard: {}", activa);
            return activa;
        } catch (Exception e) {
            logger.info("Validacion sesion activa en dashboard: false");
            return false;
        }
    }
}