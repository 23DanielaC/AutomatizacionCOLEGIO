package co.com.AutomatizacionInternet.userinterfaces;

import net.serenitybdd.core.pages.PageObject;
import net.serenitybdd.screenplay.targets.Target;
import org.openqa.selenium.By;

public class HorarioPage extends PageObject {

    public static final Target TITULO =
            Target.the("titulo Horario del Estudiante")
                    .located(By.xpath("//h3[contains(normalize-space(.),'Horario del Estudiante')]"));

    public static final Target BOTON_DESCARGAR_PDF =
            Target.the("boton Descargar PDF")
                    .located(By.xpath("//a[contains(@class,'btn-danger') and contains(normalize-space(.),'Descargar PDF')]"));

    public static final Target TABLA_HORARIO =
            Target.the("tabla del horario")
                    .located(By.cssSelector("table.table.table-bordered"));
}