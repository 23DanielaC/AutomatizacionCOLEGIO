package co.com.AutomatizacionInternet.userinterfaces;

import net.serenitybdd.core.pages.PageObject;
import net.serenitybdd.screenplay.targets.Target;
import net.thucydides.core.annotations.DefaultUrl;
import org.openqa.selenium.By;

@DefaultUrl("http://localhost/colegio_rosario/public/cursos")
public class CursosPage extends PageObject {

    public static final Target TITULO =
            Target.the("titulo Cursos")
                    .located(By.xpath("//h2[contains(normalize-space(.),'Cursos')]"));

    public static final Target BOTON_AGREGAR =
            Target.the("boton Agregar Curso")
                    .located(By.xpath("//a[contains(@class,'btn-success') and contains(normalize-space(.),'Agregar Curso')]"));

    public static final Target TABLA =
            Target.the("tabla de cursos")
                    .located(By.cssSelector("table.table"));

    public static final Target FILAS_TABLA =
            Target.the("filas de la tabla de cursos")
                    .located(By.cssSelector("table.table tbody tr"));
}
