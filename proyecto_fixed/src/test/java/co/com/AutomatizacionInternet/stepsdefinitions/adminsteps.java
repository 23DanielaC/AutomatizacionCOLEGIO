package co.com.AutomatizacionInternet.stepsdefinitions;

import co.com.AutomatizacionInternet.models.DatosPrueba;
import co.com.AutomatizacionInternet.questions.LaTablaContieneTexto;
import co.com.AutomatizacionInternet.questions.LaTablaNoContieneTexto;
import co.com.AutomatizacionInternet.tasks.EliminarEstudiante;
import co.com.AutomatizacionInternet.tasks.EsperarElemento;
import co.com.AutomatizacionInternet.tasks.NavegarA;
import co.com.AutomatizacionInternet.tasks.RegistrarEstudiante;
import co.com.AutomatizacionInternet.userinterfaces.CursosPage;
import co.com.AutomatizacionInternet.userinterfaces.EstudiantesPage;
import co.com.AutomatizacionInternet.userinterfaces.EvaluacionesPage;
import co.com.AutomatizacionInternet.userinterfaces.InscripcionesPage;
import io.cucumber.java.es.Cuando;
import io.cucumber.java.es.Entonces;

import static net.serenitybdd.screenplay.GivenWhenThen.seeThat;
import static net.serenitybdd.screenplay.actors.OnStage.theActorInTheSpotlight;
import static org.hamcrest.Matchers.is;

public class adminsteps {

    @Cuando("^el administrador navega al modulo de estudiantes$")
    public void irEstudiantes() {
        theActorInTheSpotlight().attemptsTo(
                NavegarA.laRuta("estudiantes"),
                EsperarElemento.seaVisible(EstudiantesPage.TITULO)
        );
    }

    @Cuando("^el administrador navega al modulo de cursos$")
    public void irCursos() {
        theActorInTheSpotlight().attemptsTo(
                NavegarA.laRuta("cursos"),
                EsperarElemento.seaVisible(CursosPage.TITULO)
        );
    }

    @Cuando("^el administrador navega al modulo de inscripciones$")
    public void irInscripciones() {
        theActorInTheSpotlight().attemptsTo(
                NavegarA.laRuta("inscripciones"),
                EsperarElemento.seaVisible(InscripcionesPage.TITULO)
        );
    }

    @Cuando("^el administrador navega al modulo de evaluaciones$")
    public void irEvaluaciones() {
        theActorInTheSpotlight().attemptsTo(
                NavegarA.laRuta("evaluaciones"),
                EsperarElemento.seaVisible(EvaluacionesPage.TITULO)
        );
    }

    @Cuando("^el administrador navega al reporte de notas$")
    public void irReportes() {
        theActorInTheSpotlight().attemptsTo(
                NavegarA.laRuta("reportes/notas"),
                EsperarElemento.seaVisible(co.com.AutomatizacionInternet.userinterfaces.ReportesPage.TITULO_NOTAS)
        );
    }

    @Cuando("^el administrador registra un nuevo estudiante de prueba$")
    public void registrarEstudiante() {
        theActorInTheSpotlight().attemptsTo(RegistrarEstudiante.dePrueba());
    }

    @Entonces("^deberia validar que el estudiante aparece en la tabla$")
    public void validarEstudianteEnTabla() {
        String documento = theActorInTheSpotlight().recall(DatosPrueba.DOCUMENTO_ESTUDIANTE);
        theActorInTheSpotlight().attemptsTo(EsperarElemento.seaVisible(EstudiantesPage.TABLA));
        theActorInTheSpotlight().should(
                seeThat("estudiante registrado visible",
                        LaTablaContieneTexto.en(EstudiantesPage.TABLA, documento), is(true))
        );
    }

    @Cuando("^el administrador elimina el estudiante de prueba$")
    public void eliminarEstudiante() {
        theActorInTheSpotlight().attemptsTo(EliminarEstudiante.dePrueba());
    }

    @Entonces("^deberia validar que el estudiante ya no aparece en la tabla$")
    public void validarEstudianteEliminado() {
        String documento = theActorInTheSpotlight().recall(DatosPrueba.DOCUMENTO_ESTUDIANTE);
        theActorInTheSpotlight().attemptsTo(EsperarElemento.seaVisible(EstudiantesPage.TITULO));
        theActorInTheSpotlight().should(
                seeThat("estudiante eliminado",
                        LaTablaNoContieneTexto.en(EstudiantesPage.TABLA, documento), is(true))
        );
    }
}