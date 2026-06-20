# language: es
# Autora: Daniela Calderon
@Login @Autenticacion
Característica: Validaciones de inicio de sesion en Colegio Rosario
  Como Daniela Calderon
  Quiero validar el formulario de login
  Para comprobar credenciales correctas e incorrectas

  Antecedentes:
    Dado que el usuario abre la pagina de login del Colegio Rosario

  @Negativo
  Esquema del escenario: Inicio de sesion con datos invalidos
    Cuando se autentica con el correo "<correo>" y la contrasena "<contrasena>"
    Entonces deberia validar el resultado de login "<resultado>"

    Ejemplos:
      | correo                     | contrasena      | resultado                |
      | inexistente@rosario.edu.co | claveincorrecta | Credenciales incorrectas |
      | admin@rosario.edu.co       | claveincorrecta | Credenciales incorrectas |
      | cmartinez@rosario.edu.co   | claveincorrecta | Credenciales incorrectas |
      |                            |                 | permanece en login       |
      |                            | 123456          | permanece en login       |
      | admin@rosario.edu.co       |                 | permanece en login       |
      | fake@rosario.edu.co        | 123456          | Credenciales incorrectas |

  @Borde @CaracteresEspeciales
  Escenario: Correo con caracteres especiales
    Cuando se autentica con el correo "@#$%&*()!?" y la contrasena "123456"
    Entonces deberia validar que permanece en la pagina de login

  @Borde @ContrasenaConEspacios
  Escenario: Contrasena compuesta solo por espacios
    Cuando se autentica con el correo "admin@rosario.edu.co" y la contrasena "     "
    Entonces deberia validar el mensaje de error "Credenciales incorrectas" en el login

  @Borde @EspaciosAlrededor
  Escenario: Correo valido rodeado de espacios
    Cuando se autentica con el correo "  admin@rosario.edu.co  " y la contrasena "123456"
    Entonces deberia validar su nombre "Administrador" en el mensaje de bienvenida

  @Borde @LongitudMaxima
  Escenario: Correo con longitud excesiva
    Cuando se autentica con el correo "correodemasiadolargoquesuperacualquierlimiterazonabledelcampo1234567890@rosario.edu.co" y la contrasena "123456"
    Entonces deberia validar que permanece en la pagina de login