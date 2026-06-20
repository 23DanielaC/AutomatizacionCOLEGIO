# language: es
# Autora: Daniela Calderon
@EvaluacionesAdmin @Administrador
Característica: Consulta de evaluaciones por administrador
  Como Daniela Calderon
  Quiero consultar las evaluaciones del colegio
  Para validar la gestion academica

  @Positivo @ConsultaEvaluacionesAdmin
  Escenario: Administrador consulta evaluaciones y exportacion
    Dado que el administrador ingresa una sola vez al sistema
    Cuando el administrador navega al modulo de evaluaciones
    Entonces deberia validar el titulo de la pagina de evaluaciones
    Y deberia validar el boton exportar CSV de evaluaciones visible