package co.com.AutomatizacionInternet.questions;

import co.com.AutomatizacionInternet.userinterfaces.DashboardPage;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Question;
import net.serenitybdd.screenplay.questions.Text;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class ValidacionLogin implements Question<Boolean> {

    private static final Logger logger = LoggerFactory.getLogger(ValidacionLogin.class);
    private final String textoEsperado;

    public ValidacionLogin(String textoEsperado) {
        this.textoEsperado = textoEsperado;
    }

    public static ValidacionLogin elMensajeBienvenidaContiene(String textoEsperado) {
        return new ValidacionLogin(textoEsperado);
    }

    @Override
    public Boolean answeredBy(Actor actor) {
        try {
            String textoReal = Text.of(DashboardPage.MENSAJE_BIENVENIDA)
                    .answeredBy(actor)
                    .trim();

            logger.info("Validando login -> esperado: '{}' | mostrado: '{}'", textoEsperado, textoReal);

            return textoReal.toLowerCase().contains(textoEsperado.toLowerCase());
        } catch (Exception e) {
            logger.error("Error al validar bienvenida: {}", e.getMessage(), e);
            return false;
        }
    }
}
