package co.com.AutomatizacionInternet.userinterfaces;

import net.serenitybdd.screenplay.targets.Target;
import org.openqa.selenium.By;

public class LayoutPage {

    public static final Target NAVBAR_BRAND =
            Target.the("marca del navbar Colegio Rosario")
                    .located(By.cssSelector("a.navbar-brand"));

    public static final Target NAV_ESTUDIANTES =
            Target.the("enlace Estudiantes del menu")
                    .located(By.xpath("//a[contains(@class,'nav-link') and contains(normalize-space(.),'Estudiantes')]"));

    public static final Target NAV_CURSOS =
            Target.the("enlace Cursos del menu")
                    .located(By.xpath("//a[contains(@class,'nav-link') and contains(normalize-space(.),'Cursos')]"));

    public static final Target NAV_INSCRIPCIONES =
            Target.the("enlace Inscripciones del menu")
                    .located(By.xpath("//a[contains(@class,'nav-link') and contains(normalize-space(.),'Inscripciones')]"));

    public static final Target NAV_EVALUACIONES =
            Target.the("enlace Evaluaciones del menu")
                    .located(By.xpath("//a[contains(@class,'nav-link') and contains(normalize-space(.),'Evaluaciones')]"));

    public static final Target BOTON_CERRAR_SESION =
            Target.the("boton Cerrar sesion")
                    .located(By.xpath("//a[contains(@class,'btn-danger') and contains(normalize-space(.),'Cerrar sesión')]"));
}