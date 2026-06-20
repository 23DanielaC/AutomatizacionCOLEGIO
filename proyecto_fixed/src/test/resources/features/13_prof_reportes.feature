# language: es
# Autora: Daniela Calderon
@ReportesProfesor @Profesor
Característica: Reportes academicos del profesor
  Como Daniela Calderon
  Quiero consultar el reporte de notas
  Para revisar calificaciones

  @Positivo @ReporteNotasProfesor
  Escenario: Profesor consulta reporte de notas

    Dado que el profesor ingresa una sola vez al sistema
    Cuando navega al reporte de notas
    Entonces deberia validar el titulo del reporte de notas
    Y deberia validar el boton descargar CSV del reporte visible