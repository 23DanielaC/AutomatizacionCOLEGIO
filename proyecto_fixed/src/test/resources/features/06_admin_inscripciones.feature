# language: es
# Autora: Daniela Calderon
@InscripcionesAdmin @Administrador
Característica: Gestion de inscripciones por administrador
  Como Daniela Calderon
  Quiero consultar inscripciones
  Para validar la asignacion de estudiantes

  @Positivo @InscripcionesAdministrador
  Escenario: Administrador consulta inscripciones
    Dado que el administrador ingresa una sola vez al sistema
    Cuando el administrador navega al modulo de inscripciones
    Entonces deberia validar el titulo de la pagina de inscripciones
    Y deberia validar el selector de estudiante visible