package co.com.AutomatizacionInternet.userinterfaces;

import net.serenitybdd.core.pages.PageObject;
import net.serenitybdd.screenplay.targets.Target;
import net.thucydides.core.annotations.DefaultUrl;
import org.openqa.selenium.By;

@DefaultUrl("http://localhost/colegio_rosario/public/reportes/notas")
public class ReportesPage extends PageObject {

    public static final Target TITULO_NOTAS =
            Target.the("titulo Reporte de Notas")
                    .located(By.xpath("//h2[contains(normalize-space(.),'Reporte de Notas')]"));

    public static final Target BOTON_DESCARGAR_CSV =
            Target.the("boton Descargar CSV")
                    .located(By.xpath("//a[contains(@class,'btn-success') and contains(normalize-space(.),'Descargar CSV')]"));

    public static final Target TABLA =
            Target.the("tabla del reporte")
                    .located(By.cssSelector("table.table"));
}
