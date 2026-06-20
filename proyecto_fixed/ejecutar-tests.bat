@echo off
cd /d "%~dp0"
echo ========================================
echo  Automatizacion Colegio Rosario - Tests
echo ========================================
echo.
echo [1/5] Deteniendo procesos bloqueados...
call gradlew.bat --stop >nul 2>&1
taskkill /F /IM chromedriver.exe /T >nul 2>&1
timeout /t 2 /nobreak >nul

echo [2/5] Iniciando Apache (XAMPP)...
if exist "C:\xampp\apache\bin\httpd.exe" (
    tasklist /FI "IMAGENAME eq httpd.exe" 2>nul | find /I "httpd.exe" >nul
    if errorlevel 1 start "" /B "C:\xampp\apache\bin\httpd.exe"
)

echo [3/5] Iniciando MySQL (XAMPP)...
if exist "C:\xampp\mysql\bin\mysqld.exe" (
    tasklist /FI "IMAGENAME eq mysqld.exe" 2>nul | find /I "mysqld.exe" >nul
    if errorlevel 1 start "" /B "C:\xampp\mysql\bin\mysqld.exe" --defaults-file=C:\xampp\mysql\bin\my.ini
)
timeout /t 5 /nobreak >nul

echo [4/5] Verificando aplicacion...
powershell -NoProfile -Command "try { (Invoke-WebRequest -Uri 'http://localhost/colegio_rosario/public/login' -UseBasicParsing -TimeoutSec 15).StatusCode } catch { exit 1 }" >nul
if errorlevel 1 (
    echo ERROR: La app no responde en http://localhost/colegio_rosario/public/login
    echo Verifica XAMPP, la BD colegio_rosario y la carpeta en htdocs.
    exit /b 1
)

echo [5/5] Ejecutando 19 features...
call gradlew.bat clean test --no-daemon
if errorlevel 1 goto error
echo.
echo BUILD SUCCESSFUL
echo Reporte Serenity: target\site\serenity\index.html
exit /b 0
:error
echo.
echo BUILD FAILED - revisa test-output.log o build\reports\tests\test\index.html
exit /b 1