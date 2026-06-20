# language: es
# Autora: Daniela Calderon
@DashboardAdmin @Administrador
Característica: Panel principal del administrador
  Como Daniela Calderon
  Quiero ver el dashboard con sus accesos
  Para ingresar a los modulos del sistema

  @Positivo @DashboardAdministrador
  Escenario: Administrador visualiza el panel principal
    Dado que el administrador ingresa una sola vez al sistema
    Cuando visualiza el panel principal
    Entonces deberia validar su nombre "Administrador" en el mensaje de bienvenida
    Y deberia validar las tarjetas de acceso del administrador