package co.com.AutomatizacionInternet.userinterfaces;

import net.serenitybdd.core.pages.PageObject;
import net.serenitybdd.screenplay.targets.Target;
import net.thucydides.core.annotations.DefaultUrl;
import org.openqa.selenium.By;

@DefaultUrl("http://localhost/colegio_rosario/public/evaluaciones/crear")
public class EvaluacionesCreatePage extends PageObject {

    public static final Target TITULO =
            Target.the("titulo Nueva Evaluacion")
                    .located(By.xpath("//h2[contains(normalize-space(.),'Nueva Evaluación')]"));

    public static final Target CAMPO_TITULO =
            Target.the("campo titulo de evaluacion")
                    .located(By.name("titulo"));

    public static final Target SELECT_MATERIA =
            Target.the("selector de materia")
                    .located(By.name("materia_id"));

    public static final Target SELECT_CURSO =
            Target.the("selector de curso")
                    .located(By.name("curso_id"));

    public static final Target SELECT_PROFESOR =
            Target.the("selector de profesor")
                    .located(By.name("profesor_id"));

    public static final Target SELECT_TIPO =
            Target.the("selector de tipo de evaluacion")
                    .located(By.name("tipo"));

    public static final Target CAMPO_FECHA =
            Target.the("campo fecha de evaluacion")
                    .located(By.name("fecha"));

    public static final Target CAMPO_PORCENTAJE =
            Target.the("campo porcentaje de evaluacion")
                    .located(By.name("porcentaje"));

    public static final Target BOTON_GUARDAR =
            Target.the("boton Guardar evaluacion")
                    .located(By.xpath("//button[@type='submit' and contains(normalize-space(.),'Guardar')]"));
}