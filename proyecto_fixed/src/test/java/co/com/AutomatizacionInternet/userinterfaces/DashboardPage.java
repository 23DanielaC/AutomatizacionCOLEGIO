package co.com.AutomatizacionInternet.userinterfaces;

import net.serenitybdd.core.pages.PageObject;
import net.serenitybdd.screenplay.targets.Target;
import net.thucydides.core.annotations.DefaultUrl;
import org.openqa.selenium.By;

@DefaultUrl("http://localhost/colegio_rosario/public/dashboard")
public class DashboardPage extends PageObject {

    public static final Target MENSAJE_BIENVENIDA =
            Target.the("mensaje de bienvenida del dashboard")
                    .located(By.xpath("//h2[contains(@class,'text-center') and contains(text(),'Bienvenid@')]"));

    public static final Target ENLACE_ESTUDIANTES =
            Target.the("tarjeta Entrar a Estudiantes")
                    .located(By.xpath("//div[contains(@class,'bg-primary')]//a[contains(text(),'Entrar')]"));

    public static final Target ENLACE_CURSOS =
            Target.the("tarjeta Entrar a Cursos")
                    .located(By.xpath("//div[contains(@class,'bg-dark')]//a[contains(text(),'Entrar')]"));

    public static final Target BOTON_EVALUACIONES =
            Target.the("boton Evaluaciones del dashboard")
                    .located(By.xpath("//a[contains(text(),'Evaluaciones')]"));

    public static final Target TARJETA_MIS_CURSOS =
            Target.the("tarjeta Mis Cursos del profesor")
                    .located(By.xpath("//h4[contains(text(),'Mis Cursos')]"));
}
