# language: es
# Autora: Daniela Calderon
@EstudiantesProfesor @Profesor
Característica: Consulta de estudiantes por profesor
  Como Daniela Calderon
  Quiero consultar la lista de estudiantes
  Para validar la informacion academica

  @Positivo @ConsultaEstudiantes
  Escenario: Profesor consulta el modulo de estudiantes
    Dado que el profesor ingresa una sola vez al sistema
    Cuando navega al modulo de estudiantes
    Entonces deberia validar el titulo de la pagina de estudiantes
    Y deberia validar que la tabla de estudiantes tiene registros