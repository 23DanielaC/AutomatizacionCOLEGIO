# language: es
# Autora: Daniela Calderon
@ReportesAdmin @Administrador
Característica: Reportes academicos del administrador
  Como Daniela Calderon
  Quiero consultar el reporte de notas
  Para validar el rendimiento estudiantil

  @Positivo @ReporteNotasAdmin
  Escenario: Administrador consulta reporte de notas
    Dado que el administrador ingresa una sola vez al sistema
    Cuando el administrador navega al reporte de notas
    Entonces deberia validar el titulo del reporte de notas
    Y deberia validar el boton descargar CSV del reporte visible