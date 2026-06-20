# language: es
# Autora: Daniela Calderon
@GestionEvaluaciones @Profesor
Característica: Gestion de evaluaciones por profesor
  Como Daniela Calderon
  Quiero crear y eliminar evaluaciones
  Para administrar las actividades academicas

  @Positivo @CRUDEvaluacion
  Escenario: Profesor crea y elimina una evaluacion de prueba
    Dado que el profesor ingresa una sola vez al sistema
    Cuando el profesor navega al modulo de evaluaciones
    Entonces deberia validar el titulo de la pagina de evaluaciones
    Cuando el profesor crea una nueva evaluacion de prueba
    Entonces deberia validar que la evaluacion aparece en la tabla
    Cuando el profesor elimina la evaluacion de prueba
    Entonces deberia validar que la evaluacion ya no aparece en la tabla