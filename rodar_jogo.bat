@echo off
echo Compilando as alteracoes do jogo...
"C:\Program Files\Java\jdk-26.0.1\bin\javac.exe" -d out -sourcepath src src/Main.java

if %ERRORLEVEL% NEQ 0 (
    echo.
    echo ----------------------------------------------------
    echo ERRO NA COMPILACAO! Verifique o codigo modificado.
    echo ----------------------------------------------------
    pause
    exit /b
)

echo.
echo Compilacao finalizada com sucesso! Iniciando o jogo...
"C:\Program Files\Java\jdk-26.0.1\bin\java.exe" -cp out Main
