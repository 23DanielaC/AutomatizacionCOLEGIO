# language: es
# Autora: Daniela Calderon
@DashboardProfesor @Profesor
Característica: Panel principal del profesor
  Como Daniela Calderon
  Quiero ver mi dashboard personalizado
  Para acceder a mis cursos y modulos

  @Positivo @DashboardProfesor
  Escenario: Profesor visualiza el panel principal
    Dado que el profesor ingresa una sola vez al sistema
    Cuando visualiza el panel principal
    Entonces deberia validar su nombre "Carlos" en el mensaje de bienvenida
    Y deberia validar la seccion Mis Cursos del profesor