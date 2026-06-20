# language: es
# Autora: Daniela Calderon
@FlujoProfesor @Profesor
Característica: Flujo completo del profesor en Colegio Rosario
  Como Daniela Calderon
  Quiero recorrer los modulos del profesor
  Para validar cada pantalla del rol profesor

  @Positivo @FlujoProfesor
  Escenario: Profesor ingresa una vez y valida modulos en orden

    Dado que el profesor ingresa una sola vez al sistema
    Entonces deberia validar su nombre "Carlos" en el mensaje de bienvenida
    Y deberia validar la seccion Mis Cursos del profesor

    Cuando navega al modulo de estudiantes
    Entonces deberia validar el titulo de la pagina de estudiantes
    Y deberia validar que la tabla de estudiantes tiene registros

    Cuando el profesor navega al modulo de evaluaciones
    Entonces deberia validar el titulo de la pagina de evaluaciones
    Y deberia validar el boton exportar CSV de evaluaciones visible

    Cuando navega al modulo de inscripciones
    Entonces deberia validar el titulo de la pagina de inscripciones
    Y deberia validar el boton ver horario visible

    Cuando consulta el horario del estudiante
    Entonces deberia validar el titulo del horario del estudiante
    Y deberia validar el enlace descargar PDF visible

    Cuando navega al reporte de notas
    Entonces deberia validar el titulo del reporte de notas
    Y deberia validar el boton descargar CSV del reporte visible

    Cuando cierra sesion desde el menu
    Entonces deberia validar que regresa al formulario de login