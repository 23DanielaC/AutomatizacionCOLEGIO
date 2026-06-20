package co.com.AutomatizacionInternet.questions;

import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Question;
import net.serenitybdd.screenplay.questions.Text;
import net.serenitybdd.screenplay.targets.Target;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class LaPaginaMuestraTitulo implements Question<Boolean> {

    private static final Logger logger = LoggerFactory.getLogger(LaPaginaMuestraTitulo.class);
    private final Target titulo;
    private final String textoEsperado;

    public LaPaginaMuestraTitulo(Target titulo, String textoEsperado) {
        this.titulo = titulo;
        this.textoEsperado = textoEsperado;
    }

    public static LaPaginaMuestraTitulo conTexto(Target titulo, String textoEsperado) {
        return new LaPaginaMuestraTitulo(titulo, textoEsperado);
    }

    @Override
    public Boolean answeredBy(Actor actor) {
        try {
            String texto = Text.of(titulo).answeredBy(actor);
            logger.info("Validando titulo -> esperado: '{}' | mostrado: '{}'", textoEsperado, texto);
            return texto.contains(textoEsperado);
        } catch (Exception e) {
            logger.error("Error validando titulo: {}", e.getMessage(), e);
            return false;
        }
    }
}
