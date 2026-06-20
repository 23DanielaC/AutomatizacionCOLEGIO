# language: es
# Autora: Daniela Calderon
@GestionEstudiantes @Administrador
Característica: Gestion de estudiantes del administrador
  Como Daniela Calderon
  Quiero registrar y eliminar estudiantes
  Para mantener la base de datos del colegio

  @Positivo @CRUDEstudiante
  Escenario: Administrador registra y elimina un estudiante de prueba
    Dado que el administrador ingresa una sola vez al sistema
    Cuando el administrador navega al modulo de estudiantes
    Entonces deberia validar el titulo de la pagina de estudiantes
    Y deberia validar el boton nuevo estudiante visible
    Cuando el administrador registra un nuevo estudiante de prueba
    Entonces deberia validar que el estudiante aparece en la tabla
    Cuando el administrador elimina el estudiante de prueba
    Entonces deberia validar que el estudiante ya no aparece en la tabla