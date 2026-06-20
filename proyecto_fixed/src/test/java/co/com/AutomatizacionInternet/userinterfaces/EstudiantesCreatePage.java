package co.com.AutomatizacionInternet.userinterfaces;

import net.serenitybdd.core.pages.PageObject;
import net.serenitybdd.screenplay.targets.Target;
import net.thucydides.core.annotations.DefaultUrl;
import org.openqa.selenium.By;

@DefaultUrl("http://localhost/colegio_rosario/public/estudiantes/create")
public class EstudiantesCreatePage extends PageObject {

    public static final Target TITULO =
            Target.the("titulo Registrar Estudiante")
                    .located(By.xpath("//h2[contains(text(),'Registrar Estudiante')]"));

    public static final Target CAMPO_NOMBRE =
            Target.the("campo nombre del estudiante")
                    .located(By.name("nombre"));

    public static final Target CAMPO_DOCUMENTO =
            Target.the("campo documento del estudiante")
                    .located(By.name("documento"));

    public static final Target CAMPO_CORREO =
            Target.the("campo correo del estudiante")
                    .located(By.name("correo"));

    public static final Target CAMPO_TELEFONO =
            Target.the("campo telefono del estudiante")
                    .located(By.name("telefono"));

    public static final Target BOTON_GUARDAR =
            Target.the("boton Guardar estudiante")
                    .located(By.xpath("//button[contains(@class,'btn-success') and contains(normalize-space(.),'Guardar')]"));
}