package co.com.AutomatizacionInternet.userinterfaces;

import net.serenitybdd.core.pages.PageObject;
import net.serenitybdd.screenplay.targets.Target;
import net.thucydides.core.annotations.DefaultUrl;
import org.openqa.selenium.By;

@DefaultUrl("http://localhost/colegio_rosario/public/login")
public class LoginPage extends PageObject {

    public static final Target TITULO_LOGIN =
            Target.the("titulo de la pagina de login")
                    .located(By.xpath("//h4[contains(normalize-space(.),'Bienvenido al Colegio Rosario')]"));

    public static final Target CAMPO_CORREO =
            Target.the("campo correo electronico")
                    .located(By.name("correo"));

    public static final Target CAMPO_CONTRASENA =
            Target.the("campo contrasena")
                    .located(By.name("password"));

    public static final Target BOTON_INGRESAR =
            Target.the("boton Ingresar")
                    .located(By.xpath("//button[@type='submit' and contains(normalize-space(.),'Ingresar')]"));

    public static final Target MENSAJE_ERROR =
            Target.the("mensaje de error de login")
                    .located(By.cssSelector("div.alert.alert-danger"));

    public static final Target ENLACE_REGISTRO =
            Target.the("enlace Registrarse")
                    .located(By.xpath("//a[contains(@class,'btn-success') and contains(normalize-space(.),'Registrarse')]"));
}
