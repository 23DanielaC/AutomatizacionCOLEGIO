package co.com.AutomatizacionInternet.questions;

import co.com.AutomatizacionInternet.userinterfaces.LoginPage;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Question;
import net.serenitybdd.screenplay.questions.Text;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class ValidacionErrorLogin implements Question<Boolean> {

    private static final Logger logger = LoggerFactory.getLogger(ValidacionErrorLogin.class);
    private final String mensajeEsperado;

    public ValidacionErrorLogin(String mensajeEsperado) {
        this.mensajeEsperado = mensajeEsperado;
    }

    public static ValidacionErrorLogin elMensajeContiene(String mensajeEsperado) {
        return new ValidacionErrorLogin(mensajeEsperado);
    }

    @Override
    public Boolean answeredBy(Actor actor) {
        try {
            String textoReal = Text.of(LoginPage.MENSAJE_ERROR).answeredBy(actor).trim();
            logger.info("Validando error login -> esperado: '{}' | mostrado: '{}'", mensajeEsperado, textoReal);
            return textoReal.toLowerCase().contains(mensajeEsperado.toLowerCase());
        } catch (Exception e) {
            logger.error("Error al validar mensaje de error: {}", e.getMessage(), e);
            return false;
        }
    }
}
