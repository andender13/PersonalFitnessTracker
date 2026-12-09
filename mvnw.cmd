@echo off
setlocal
set "MAVEN_VERSION=3.9.7"
set "MAVEN_HOME=%USERPROFILE%\.m2\wrapper\dists\apache-maven-%MAVEN_VERSION%-bin\codex"
set "MAVEN_CMD=%MAVEN_HOME%\apache-maven-%MAVEN_VERSION%\bin\mvn.cmd"

if exist "%MAVEN_CMD%" goto run_maven

for /d %%D in ("%USERPROFILE%\.m2\wrapper\dists\apache-maven-%MAVEN_VERSION%-bin\*") do if exist "%%~fD\apache-maven-%MAVEN_VERSION%\bin\mvn.cmd" (
  set "MAVEN_CMD=%%~fD\apache-maven-%MAVEN_VERSION%\bin\mvn.cmd"
  goto run_maven
)

set "MAVEN_ZIP=%TEMP%\apache-maven-%MAVEN_VERSION%-bin.zip"
set "MAVEN_EXTRACT=%TEMP%\codex-maven-%MAVEN_VERSION%"
set "MAVEN_DOWNLOAD=https://repo.maven.apache.org/maven2/org/apache/maven/apache-maven/%MAVEN_VERSION%/apache-maven-%MAVEN_VERSION%-bin.zip"

echo Downloading Apache Maven %MAVEN_VERSION%...
powershell -NoProfile -ExecutionPolicy Bypass -Command "$ErrorActionPreference='Stop'; Invoke-WebRequest -Uri '%MAVEN_DOWNLOAD%' -OutFile '%MAVEN_ZIP%'; Expand-Archive -LiteralPath '%MAVEN_ZIP%' -DestinationPath '%MAVEN_EXTRACT%' -Force; New-Item -ItemType Directory -Force -Path '%MAVEN_HOME%' | Out-Null; Move-Item -LiteralPath '%MAVEN_EXTRACT%\apache-maven-%MAVEN_VERSION%' -Destination '%MAVEN_HOME%\apache-maven-%MAVEN_VERSION%' -Force"
if errorlevel 1 exit /b %errorlevel%
del "%MAVEN_ZIP%" >nul 2>nul
rmdir "%MAVEN_EXTRACT%" >nul 2>nul

:run_maven
call "%MAVEN_CMD%" %*
exit /b %errorlevel%
