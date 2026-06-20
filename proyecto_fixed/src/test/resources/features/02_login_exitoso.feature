# language: es
# Autora: Daniela Calderon
@LoginPositivo @Autenticacion
Característica: Inicio de sesion exitoso en Colegio Rosario
  Como Daniela Calderon
  Quiero iniciar sesion correctamente
  Para acceder al dashboard segun mi rol

  @Positivo @LoginAdmin
  Escenario: Administrador inicia sesion exitosamente
    Dado que el administrador ingresa una sola vez al sistema
    Entonces deberia validar su nombre "Administrador" en el mensaje de bienvenida
    Y deberia validar las tarjetas de acceso del administrador

  @Positivo @LoginProfesor
  Escenario: Profesor inicia sesion exitosamente
    Dado que el profesor ingresa una sola vez al sistema
    Entonces deberia validar su nombre "Carlos" en el mensaje de bienvenida
    Y deberia validar la seccion Mis Cursos del profesor