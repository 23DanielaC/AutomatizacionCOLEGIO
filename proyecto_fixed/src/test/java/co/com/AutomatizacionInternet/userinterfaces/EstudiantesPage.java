package co.com.AutomatizacionInternet.userinterfaces;

import net.serenitybdd.core.pages.PageObject;
import net.serenitybdd.screenplay.targets.Target;
import net.thucydides.core.annotations.DefaultUrl;
import org.openqa.selenium.By;

@DefaultUrl("http://localhost/colegio_rosario/public/estudiantes")
public class EstudiantesPage extends PageObject {

    public static final Target TITULO =
            Target.the("titulo Gestion de Estudiantes")
                    .located(By.xpath("//h2[contains(normalize-space(.),'Gestión de Estudiantes')]"));

    public static final Target BOTON_NUEVO =
            Target.the("boton Nuevo estudiante")
                    .located(By.xpath("//a[contains(@class,'btn-success') and contains(normalize-space(.),'Nuevo')]"));

    public static final Target TABLA =
            Target.the("tabla de estudiantes")
                    .located(By.cssSelector("table.table.table-bordered"));

    public static final Target FILAS_TABLA =
            Target.the("filas de la tabla de estudiantes")
                    .located(By.cssSelector("table.table.table-bordered tbody tr"));

    public static final Target MENSAJE_EXITO =
            Target.the("mensaje de exito en estudiantes")
                    .located(By.xpath("//div[contains(@class,'alert-success')]"));

    public static Target filaPorDocumento(String documento) {
        return Target.the("fila del estudiante " + documento)
                .located(By.xpath("//tr[td[contains(normalize-space(.),'" + documento + "')]]"));
    }

    public static Target botonEliminarPorDocumento(String documento) {
        return Target.the("boton eliminar estudiante " + documento)
                .located(By.xpath("//tr[td[contains(normalize-space(.),'" + documento + "')]]//button[contains(@class,'btn-danger')]"));
    }
}
