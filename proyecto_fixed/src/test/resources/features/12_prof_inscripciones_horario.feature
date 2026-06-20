# language: es
# Autora: Daniela Calderon
@HorarioEstudiante @Profesor
Característica: Inscripciones y horario del estudiante
  Como Daniela Calderon
  Quiero ver inscripciones y horario de un estudiante
  Para validar su programacion academica

  @Positivo @HorarioPDF
  Escenario: Profesor consulta inscripciones horario y enlace PDF
    Dado que el profesor ingresa una sola vez al sistema
    Cuando navega al modulo de inscripciones
    Entonces deberia validar el titulo de la pagina de inscripciones
    Y deberia validar el boton ver horario visible
    Cuando consulta el horario del estudiante
    Entonces deberia validar el titulo del horario del estudiante
    Y deberia validar el enlace descargar PDF visible
    Y deberia validar la tabla del horario visible