# language: es
# Autora: Daniela Calderon
@FlujoAdmin @Administrador
Característica: Flujo completo del administrador en Colegio Rosario
  Como Daniela Calderon
  Quiero recorrer los modulos del administrador
  Para validar cada pantalla del rol administrador

  @Positivo @FlujoAdministrador
  Escenario: Administrador ingresa una vez y valida modulos en orden

    Dado que el administrador ingresa una sola vez al sistema
    Entonces deberia validar su nombre "Administrador" en el mensaje de bienvenida
    Y deberia validar las tarjetas de acceso del administrador

    Cuando el administrador navega al modulo de estudiantes
    Entonces deberia validar el titulo de la pagina de estudiantes
    Y deberia validar que la tabla de estudiantes tiene registros

    Cuando el administrador navega al modulo de cursos
    Entonces deberia validar el titulo de la pagina de cursos
    Y deberia validar que la tabla de cursos tiene registros

    Cuando el administrador navega al modulo de inscripciones
    Entonces deberia validar el titulo de la pagina de inscripciones
    Y deberia validar el selector de estudiante visible

    Cuando el administrador navega al modulo de evaluaciones
    Entonces deberia validar el titulo de la pagina de evaluaciones
    Y deberia validar el boton exportar CSV de evaluaciones visible

    Cuando el administrador navega al reporte de notas
    Entonces deberia validar el titulo del reporte de notas
    Y deberia validar el boton descargar CSV del reporte visible

    Cuando cierra sesion desde el menu
    Entonces deberia validar que regresa al formulario de login