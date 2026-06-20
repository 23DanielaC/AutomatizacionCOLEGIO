package co.com.AutomatizacionInternet.questions;

import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Question;
import net.serenitybdd.screenplay.targets.Target;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class ValidacionElementoVisible implements Question<Boolean> {

    private static final Logger logger = LoggerFactory.getLogger(ValidacionElementoVisible.class);
    private final Target elemento;
    private final String descripcion;

    public ValidacionElementoVisible(Target elemento, String descripcion) {
        this.elemento = elemento;
        this.descripcion = descripcion;
    }

    public static ValidacionElementoVisible de(Target elemento, String descripcion) {
        return new ValidacionElementoVisible(elemento, descripcion);
    }

    @Override
    public Boolean answeredBy(Actor actor) {
        try {
            boolean visible = elemento.resolveFor(actor).isDisplayed();
            logger.info("Validacion UI [{}] -> visible: {}", descripcion, visible);
            return visible;
        } catch (Exception e) {
            logger.error("Error validando [{}]: {}", descripcion, e.getMessage());
            return false;
        }
    }
}