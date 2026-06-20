# language: es
# Autora: Daniela Calderon
@CursosAdmin @Administrador
Característica: Consulta de cursos por administrador
  Como Daniela Calderon
  Quiero consultar los cursos disponibles
  Para validar la oferta academica

  @Positivo @ConsultaCursos
  Escenario: Administrador consulta listado de cursos
    Dado que el administrador ingresa una sola vez al sistema
    Cuando el administrador navega al modulo de cursos
    Entonces deberia validar el titulo de la pagina de cursos
    Y deberia validar que la tabla de cursos tiene registros
    Y deberia validar el boton agregar curso visible