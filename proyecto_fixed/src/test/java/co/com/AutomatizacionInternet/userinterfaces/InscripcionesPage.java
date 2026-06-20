package co.com.AutomatizacionInternet.userinterfaces;

import net.serenitybdd.core.pages.PageObject;
import net.serenitybdd.screenplay.targets.Target;
import net.thucydides.core.annotations.DefaultUrl;
import org.openqa.selenium.By;

@DefaultUrl("http://localhost/colegio_rosario/public/inscripciones")
public class InscripcionesPage extends PageObject {

    public static final Target TITULO =
            Target.the("titulo Gestion de Inscripciones")
                    .located(By.xpath("//h2[contains(text(),'Gestión de Inscripciones')]"));

    public static final Target SELECT_ESTUDIANTE =
            Target.the("selector de estudiante")
                    .located(By.id("selectEstudiante"));

    public static final Target BOTON_VER_HORARIO =
            Target.the("boton Ver Horario")
                    .located(By.id("btnHorario"));

    public static final Target TABLA_INSCRIPCIONES =
            Target.the("tabla de inscripciones del estudiante")
                    .located(By.id("tablaInscripciones"));
}
