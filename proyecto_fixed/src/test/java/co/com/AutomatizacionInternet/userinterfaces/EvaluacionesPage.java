package co.com.AutomatizacionInternet.userinterfaces;

import net.serenitybdd.core.pages.PageObject;
import net.serenitybdd.screenplay.targets.Target;
import net.thucydides.core.annotations.DefaultUrl;
import org.openqa.selenium.By;

@DefaultUrl("http://localhost/colegio_rosario/public/evaluaciones")
public class EvaluacionesPage extends PageObject {

    public static final Target TITULO =
            Target.the("titulo Evaluaciones")
                    .located(By.xpath("//h2[contains(normalize-space(.),'Evaluaciones')]"));

    public static final Target BOTON_NUEVA =
            Target.the("boton Nueva Evaluacion")
                    .located(By.xpath("//a[contains(@class,'btn-primary') and contains(normalize-space(.),'Nueva Evaluación')]"));

    public static final Target BOTON_EXPORTAR_CSV =
            Target.the("boton Exportar CSV")
                    .located(By.xpath("//a[contains(@class,'btn-success') and contains(normalize-space(.),'Exportar CSV')]"));

    public static final Target TABLA =
            Target.the("tabla de evaluaciones")
                    .located(By.cssSelector("table.table.table-hover"));

    public static final Target MENSAJE_EXITO =
            Target.the("mensaje de exito en evaluaciones")
                    .located(By.xpath("//div[contains(@class,'alert-success')]"));

    public static Target botonEliminarPorTitulo(String titulo) {
        return Target.the("boton eliminar evaluacion " + titulo)
                .located(By.xpath("//tr[.//strong[contains(normalize-space(.),'" + titulo + "')]]//a[contains(@href,'eliminar')]"));
    }

    public static Target filaPorTitulo(String titulo) {
        return Target.the("fila evaluacion " + titulo)
                .located(By.xpath("//tr[.//strong[contains(normalize-space(.),'" + titulo + "')]]"));
    }
}